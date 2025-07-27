import { useEffect, useState } from 'react'
import './App.css'

interface User {
  id: number
  firstName: string
  lastName: string
  email: string
}

function App() {
  const [users, setUsers] = useState<User[]>([])

  useEffect(() => {
    // Initial retrieval of users
    fetch('http://localhost:8080/users')
      .then((res) => res.json())
      .then((data) => {
        setUsers(data)
      })
      .catch((err) => console.error('Erreur fetch users:', err))

    // SSE Listening
    const eventSource = new EventSource('http://localhost:8080/users/sse')

    eventSource.addEventListener('user-updated', (event: MessageEvent) => {
      const updatedUser: User = JSON.parse(event.data)
      setUsers((prev) => {
        const idx = prev.findIndex((u) => u.id === updatedUser.id)
        if (idx === -1) return [...prev, updatedUser]
        const list = [...prev]
        list[idx] = updatedUser
        return list
      })
    })

    eventSource.onerror = (err) => {
      console.error('Erreur SSE :', err)
      eventSource.close()
    }

    return () => {
      eventSource.close()
    }
  }, [])


  return (
    <div className="App">
      <h1>👥 Real-time users</h1>
      {users.length === 0 ? (
        <p>Waiting for data...</p>
      ) : (
        <ul>
          {users.map((user) => (
            <li key={user.id}>
              #{user.id} - {user.firstName} {user.lastName} ({user.email})
            </li>
          ))}
        </ul>
      )}
    </div>
  )
}

export default App
