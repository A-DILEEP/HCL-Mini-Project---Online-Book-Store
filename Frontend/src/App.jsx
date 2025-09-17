import { Routes, Route, Link, Navigate } from 'react-router-dom'
import Home from './components/Home.jsx'
import UserBooks from './components/UserBooks.jsx'
import AdminBooks from './components/AdminBooks.jsx'
import Cart from './components/Cart.jsx'

export default function App(){
  return (
    <div className="container">
      <header>
        <h2>📚 Bookstore</h2>
        <nav>
          <Link to="/home">Home</Link>
          <Link to="/user">User</Link>
          <Link to="/cart">Cart</Link>
          <Link to="/admin">Admin</Link>
        </nav>
      </header>

      <Routes>
        <Route path="/" element={<Navigate to="/home" replace />} />
        <Route path="/home" element={<Home />} />
        <Route path="/user" element={<UserBooks />} />
        <Route path="/cart" element={<Cart />} />
        <Route path="/admin" element={<AdminBooks />} />
        <Route path="*" element={<p style={{padding:'1rem'}}>Not Found</p>} />
      </Routes>
    </div>
  )
}
