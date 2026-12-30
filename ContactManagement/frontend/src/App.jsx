
import { useState, useEffect } from 'react'
import './App.css'

function App() {
  const [name, setName] = useState('')
  const [email, setEmail] = useState('')
  const [phone, setPhone] = useState('')

  const [contacts, setContacts] = useState([])
  const [editId, setEditId] = useState(null)

const fetchContacts = async () => {
  try {
    const response = await fetch('http://localhost:8080/api/contacts')
    const data = await response.json()
    setContacts(data)
  } catch (error) {
    console.error('Error fetching contacts:', error)
  }
}
const deleteContact = async (id) => {
  if (!window.confirm('Are you sure you want to delete this contact?')) {
    return
  }
  try {
    const response = await fetch(
      `http://localhost:8080/api/contacts/${id}`,
      {
        method: 'DELETE',
      }
    )

    if (!response.ok) {
      throw new Error('Failed to delete contact')
    }

    alert('Contact deleted successfully!')
    fetchContacts()

  } catch (error) {
    alert(error.message)
  }
}
const handleEdit = (contact) => {
  setEditId(contact.id)
  setName(contact.name)
  setEmail(contact.email)
  setPhone(contact.phone)
}
const handleUpdate = async (e) => {
  e.preventDefault()

  const updatedContact = { name, email, phone }

  try {
    const response = await fetch(
      `http://localhost:8080/api/contacts/${editId}`,
      {
        method: 'PUT',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(updatedContact),
      }
    )

    if (!response.ok) {
      throw new Error('Failed to update contact')
    }

    alert('Contact updated successfully!')

    setEditId(null)
    setName('')
    setEmail('')
    setPhone('')

    fetchContacts()
  } catch (error) {
    alert(error.message)
  }
}

useEffect(() => {
  fetchContacts()
}, [])

  const handleSubmit = async (e) => {
    e.preventDefault()

    const contact = { name, email, phone }

    try {
      const response = await fetch('http://localhost:8080/api/contacts', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(contact),
      })

      if (!response.ok) {
        throw new Error('Failed to save contact')
      }

      alert('Contact added successfully!')

      setName('')
      setEmail('')
      setPhone('')
      fetchContacts()
    } catch (error) {
      alert('Error: ' + error.message)
    }
  }

  return (
    <div className="container">
      <h1>Contact Management App</h1>

      <h2>Add New Contact</h2>

      <form onSubmit={editId !== null ? handleUpdate : handleSubmit}>
        <input
          type="text"
          placeholder="Enter Name"
          value={name}
          onChange={(e) => setName(e.target.value)}
          required
        />

        <input
          type="email"
          placeholder="Enter Email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          required
        />

        <input
          type="text"
          placeholder="Enter Phone"
          value={phone}
          onChange={(e) => setPhone(e.target.value)}
          required
        />

        <button type="submit">
          {editId !== null ? 'Update Contact' : 'Add Contact'}
        </button>
      </form>

      <h2>Contact List</h2>

      {contacts.length === 0 ? (
        <p>No contacts found.</p>
      ) : (
        
          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Phone</th>
                <th>Action</th>
              </tr>
            </thead>

            <tbody>
              {contacts.map((contact) => (
                <tr key={contact.id}>
                  <td>{contact.id}</td>
                  <td>{contact.name}</td>
                  <td>{contact.email}</td>
                  <td>{contact.phone}</td>
                  <td>
                    <button onClick={() => handleEdit(contact)}>
                      Edit
                    </button>

                    <button onClick={() => deleteContact(contact.id)}>
                      Delete
                    </button>

                  </td>
                </tr>
              ))}
            </tbody>
          </table>

      )}
    
    </div>
  )
}

export default App
