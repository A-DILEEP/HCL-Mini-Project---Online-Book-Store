import { useEffect, useState } from 'react'
export default function Toast({ message, onClose, timeout=1800 }){
  const [show, setShow] = useState(!message)
  useEffect(()=>{ if(!message) return; 
    setShow(true); 
    const t = setTimeout(()=>{ setShow(false); 
      onClose?.() }, timeout);
      return ()=>clearTimeout(t) },[message])
  if (!show || !message) return null
  return <div className="toast">{message}</div>
}
