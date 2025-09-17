import { useEffect, useState } from 'react'
import { getBooks, adminCreateBook, adminDeleteBook } from '../api'

const blank = { title:'', author:'', genre:'', price:0, inStock:true }

export default function AdminBooks(){
  const [data, setData] = useState({ content:[], page:0, size:10, totalPages:0, totalElements:0 })
  const [form, setForm] = useState(blank)
  const [error, setError] = useState('')
  const [q, setQ] = useState('')
  const [genre, setGenre] = useState('')
  const [inStock, setInStock] = useState(false)
  const [sort, setSort] = useState('title')
  const [dir, setDir] = useState('asc')
  const [page, setPage] = useState(0)
  const [size, setSize] = useState(10)

  const load = async () => {
    const params = { page, size, sort, dir }
    if (q) params.q = q
    if (genre) params.genre = genre
    if (inStock) params.inStock = true
    const res = await getBooks(params)
    setData(res)
  }
  useEffect(()=>{ load() 
  },[q, genre, inStock, sort, dir, page, size])

  const submit = async (e) => {
    e.preventDefault()
    try {
      if (!form.title.trim() || !form.author.trim()) { 
        setError('Title and Author required'); 
        return 
      }
      await adminCreateBook({ ...form, price: Number(form.price) })
      setForm(blank); 
      setError('');
      load()
    } catch(err){ setError(err?.response?.data?.error || 'Save failed') }
  }

  const del = async (id) => { if (!confirm('Delete this book?')) 
    return; 
    await adminDeleteBook(id); 
    load() }

  return (
    <div className="panel">
      <h3>Admin – Books</h3>
      <div className="grid cols-2">
        <form className="panel" onSubmit={submit}>
          <h4>Add book</h4>
          <input className="input" placeholder="Title" value={form.title} onChange={e=>setForm(f=>({...f, title:e.target.value}))} />
          <input className="input" placeholder="Author" value={form.author} onChange={e=>setForm(f=>({...f, author:e.target.value}))} />
          <input className="input" placeholder="Genre" value={form.genre} onChange={e=>setForm(f=>({...f, genre:e.target.value}))} />
          <input className="input" type="number" min="0" step="0.01" placeholder="Price" value={form.price} onChange={e=>setForm(f=>({...f, price:e.target.value}))} />
          <label style={{display:'flex', alignItems:'center', gap:'.4rem'}}>
            <input type="checkbox" checked={form.inStock} onChange={e=>setForm(f=>({...f, inStock:e.target.checked}))} /> In stock
          </label>
          {error && <div className="badge" style={{borderColor:'var(--danger)', color:'var(--danger)'}}>{error}</div>}
          <div className="actions">
            <button className="btn primary" type="submit">Create</button>
            <button type="button" className="btn" onClick={()=>setForm(blank)}>Reset</button>
          </div>
        </form>
        <div className="panel">
          <div className="filters">
            <input className="input" placeholder="Search" value={q} onChange={e=>{setPage(0); setQ(e.target.value)}} />
            <select value={genre} onChange={e=>{setPage(0); setGenre(e.target.value)}}>
              <option value="">All genres</option>
              <option value="Programming">Programming</option>
              <option value="Sci-Fi">Sci-Fi</option>
            </select>
            <label style={{display:'flex', alignItems:'center', gap:'.4rem'}}>
              <input type="checkbox" checked={inStock} onChange={e=>{setPage(0); setInStock(e.target.checked)}} /> In stock only
            </label>
            <select value={sort} onChange={e=>{setPage(0); setSort(e.target.value)}}>
              <option value="title">Title</option>
              <option value="author">Author</option>
              <option value="price">Price</option>
            </select>
            <select value={dir} onChange={e=>{setPage(0); setDir(e.target.value)}}>
              <option value="asc">Asc</option>
              <option value="desc">Desc</option>
            </select>
            <select value={size} onChange={e=>{setPage(0); setSize(parseInt(e.target.value))}}>
              <option value="5">5</option>
              <option value="10">10</option>
              <option value="20">20</option>
            </select>
          </div>
          <table className="table">
            <thead>
              <tr>
                <th>Title</th><th>Author</th><th>Genre</th><th>Price</th><th>Status</th><th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {data.content.map(b=> (
                <tr key={b.id}>
                  <td>{b.title}</td>
                  <td>{b.author}</td>
                  <td>{b.genre || '-'}</td>
                  <td>₹{b.price?.toFixed(2)}</td>
                  <td>{b.inStock? 'In' : 'Out'}</td>
                  <td className="actions">
                    <button className="btn danger" onClick={()=>del(b.id)}>Delete</button>
                  </td>
                </tr>
              ))}
              {data.content.length===0 && (
                <tr><td colSpan={6} style={{color:'var(--muted)'}}>No books</td></tr>
              )}
            </tbody>
          </table>
          <div className="pager">
            <button className="btn" disabled={page===0} onClick={()=>setPage(p=>p-1)}>Prev</button>
            <span>Page {data.page+1} / {data.totalPages}</span>
            <button className="btn" disabled={data.page+1>=data.totalPages} onClick={()=>setPage(p=>p+1)}>Next</button>
          </div>
        </div>
      </div>
    </div>
  )
}
