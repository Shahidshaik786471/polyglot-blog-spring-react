import React, { useEffect, useState } from 'react'

export default function App(){
  const [posts, setPosts] = useState([])
  const [title, setTitle] = useState('')
  const [content, setContent] = useState('')
  const [language, setLanguage] = useState('en')

  useEffect(() => { load() }, [])
  async function load(){
    const res = await fetch('http://localhost:8081/api/posts')
    setPosts(await res.json())
  }
  async function create(){
    await fetch('http://localhost:8081/api/posts', {
      method:'POST', headers:{'Content-Type':'application/json'},
      body: JSON.stringify({ title, content, language })
    })
    setTitle(''); setContent(''); setLanguage('en'); load()
  }

  return (
    <div style={{fontFamily:'system-ui', padding:20, maxWidth:800, margin:'0 auto'}}>
      <h1>Polyglot Blog</h1>
      <div style={{display:'flex', gap:8, flexDirection:'column', marginBottom:12}}>
        <input placeholder="Title" value={title} onChange={e=>setTitle(e.target.value)} />
        <textarea placeholder="Content" value={content} onChange={e=>setContent(e.target.value)} />
        <select value={language} onChange={e=>setLanguage(e.target.value)}>
          <option value="en">English</option>
          <option value="hi">Hindi</option>
          <option value="te">Telugu</option>
        </select>
        <button onClick={create}>Publish</button>
      </div>
      <ul style={{listStyle:'none', padding:0}}>
        {posts.map(p => (
          <li key={p.id} style={{border:'1px solid #ddd', padding:8, borderRadius:8, marginTop:8}}>
            <b>{p.title}</b> <i>({p.language})</i>
            <div>{p.content}</div>
          </li>
        ))}
      </ul>
    </div>
  )
}
