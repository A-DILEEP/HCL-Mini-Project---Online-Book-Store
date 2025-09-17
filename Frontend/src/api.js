import axios from 'axios'
export const api = axios.create({ baseURL: '/api' })

// Books
export const getBooks = (params) => api.get('/books', { params }).then(r=>r.data)
export const adminCreateBook = (payload) => api.post('/admin/books', payload).then(r=>r.data)
export const adminDeleteBook = (id) => api.delete(`/admin/books/${id}`)

// Carts
export const getCart = () => api.get('/cart').then(r=>r.data)
export const addToCart = (bookId, quantity=1) => api.post('/cart', { bookId, quantity }).then(r=>r.data)
export const removeCartItem = (itemId) => api.delete(`/cart/${itemId}`).then(r=>r.data)
export const checkout = () => api.post('/cart/checkout').then(r=>r.data)
