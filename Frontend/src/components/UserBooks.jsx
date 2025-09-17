import { useEffect, useState } from 'react'
import { getBooks, addToCart } from '../api'
import Toast from './Toast.jsx'

export default function UserBooks(){
  const [data, setData] = useState({ content:[], page:0, size:10, totalPages:0, totalElements:0 })
  const [loading, setLoading] = useState(true)
  const [q, setQ] = useState('')
  const [genre, setGenre] = useState('')
  const [inStock, setInStock] = useState(false)
  const [sort, setSort] = useState('title')
  const [dir, setDir] = useState('asc')
  const [page, setPage] = useState(0)
  const [size, setSize] = useState(10)
  const [toast, setToast] = useState('')

  const load = async () => {
    setLoading(true)
    const params = { page, size, sort, dir }
    if (q) params.q = q
    if (genre) params.genre = genre
    if (inStock) params.inStock = true
    const res = await getBooks(params)
    setData(res)
    setLoading(false)
  }
  useEffect(()=>{ load() 
  },[q, genre, inStock, sort, dir, page, size])

  const clickAdd = async (book) => {
    if (!book.inStock) return
    await addToCart(book.id, 1)
    setToast(`Added "${book.title}" to cart`)
  }

  return (
    <div className="panel">
      <h3>User - Catalog</h3>
      <p className="hint">Click any book row to add it to your cart.</p>
      <div className="grid" style={{gap:'.8rem'}}>
        <input className="input" placeholder="Search by title or author" value={q} onChange={e=>{setPage(0); setQ(e.target.value)}} />
        <div className="filters">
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
        {loading ? <p>Loading...</p> : (
          <>
            <table className="table">
              <thead>
                <tr>
                  <th>Title</th><th>Author</th><th>Genre</th><th>Price</th><th>Status</th>
                </tr>
              </thead>
              <tbody>
                {data.content.map(b=> (
                  <tr key={b.id} className="row" onClick={()=>clickAdd(b)} style={{cursor: b.inStock? 'pointer':'not-allowed', opacity: b.inStock?1:.6}} title={b.inStock? 'Click to add to cart':'Out of stock'}>
                    <td>{b.title}</td>
                    <td>{b.author}</td>
                    <td>{b.genre || '-'}</td>
                    <td>₹{b.price?.toFixed(2)}</td>
                    <td>{b.inStock? <span className="badge">In stock</span> : <span className="badge" style={{opacity:.7}}>Out of stock</span>}</td>
                  </tr>
                ))}
                {data.content.length===0 && <tr><td colSpan={5} style={{color:'var(--muted)'}}>No books found</td></tr>}
              </tbody>
            </table>
            <div className="pager">
              <button className="btn" disabled={page===0} onClick={()=>setPage(p=>p-1)}>Prev</button>
              <span>Page {data.page+1} / {data.totalPages}</span>
              <button className="btn" disabled={data.page+1>=data.totalPages} onClick={()=>setPage(p=>p+1)}>Next</button>
            </div>
          </>
        )}
      </div>
      <Toast message={toast} onClose={()=>setToast('')} />
    </div>
  )
}
