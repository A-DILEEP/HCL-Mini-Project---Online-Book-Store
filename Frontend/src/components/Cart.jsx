import { useEffect, useState } from 'react'
import { getCart, removeCartItem, checkout } from '../api'

export default function Cart(){
  const [cart, setCart] = useState({ items:[], total:0 })
  const load = async () => { setCart(await getCart()) }
  useEffect(()=>{ load() },[])

  const remove = async (id) => { const c = await removeCartItem(id); setCart(c) }
  const buy = async () => { const orderId = await checkout(); alert('Order placed: #' + orderId); load() }

  return (
    <div className="panel">
      <h3>Cart</h3>
      <table className="table">
        <thead>
          <tr><th>Title</th><th>Qty</th><th>Price</th><th>Subtotal</th><th></th></tr>
        </thead>
        <tbody>
          {cart.items.map(i=> (
            <tr key={i.id}>
              <td>{i.title}</td>
              <td>{i.quantity}</td>
              <td>₹{i.price?.toFixed(2)}</td>
              <td>₹{(i.price*i.quantity).toFixed(2)}</td>
              <td><button className="btn danger" onClick={()=>remove(i.id)}>Remove</button></td>
            </tr>
          ))}
          {cart.items.length===0 && <tr><td colSpan={5} style={{color:'var(--muted)'}}>Your cart is empty</td></tr>}
        </tbody>
      </table>
      <div style={{display:'flex', justifyContent:'flex-end', gap:'.5rem'}}>
        <strong>Total: ₹{cart.total.toFixed(2)}</strong>
        <button className="btn primary" onClick={buy} disabled={cart.items.length===0}>Buy</button>
      </div>
    </div>
  )
}
