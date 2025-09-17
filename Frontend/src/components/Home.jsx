import { Link } from 'react-router-dom'
export default function Home(){
  return (
    <div className="panel">
      <h2>Welcome to the Bookstore</h2>
      <p className="hint">User & Admin both see the books list. Admin can add/delete. Click a book row in User page to add to cart.</p>
      <div className="actions" style={{marginTop:'1rem'}}>
        <Link to="/user" className="btn primary">User Catalog</Link>
        <Link to="/admin" className="btn">Admin</Link>
        <Link to="/cart" className="btn">Cart</Link>
      </div>
    </div>
  )
}
