import { readFile, writeFile } from 'fs/promises'
import { resolve } from 'path'

export interface Article {
  id: number
  title: string
  content: string
  createdAt: string
  updatedAt: string
}

const DATA_FILE = resolve(process.cwd(), 'data', 'articles.json')

export async function getAllArticles(): Promise<Article[]> {
  try {
    const data = await readFile(DATA_FILE, 'utf-8')
    return JSON.parse(data)
  } catch {
    return []
  }
}

export async function getArticleById(id: number): Promise<Article | null> {
  const articles = await getAllArticles()
  return articles.find(a => a.id === id) || null
}

export async function createArticle(title: string, content: string): Promise<Article> {
  const articles = await getAllArticles()
  const newArticle: Article = {
    id: Date.now(),
    title,
    content,
    createdAt: new Date().toISOString(),
    updatedAt: new Date().toISOString()
  }
  articles.push(newArticle)
  await writeFile(DATA_FILE, JSON.stringify(articles, null, 2))
  return newArticle
}

export async function updateArticle(id: number, title: string, content: string): Promise<Article | null> {
  const articles = await getAllArticles()
  const index = articles.findIndex(a => a.id === id)
  if (index === -1) return null
  
  articles[index] = {
    ...articles[index],
    title,
    content,
    updatedAt: new Date().toISOString()
  }
  await writeFile(DATA_FILE, JSON.stringify(articles, null, 2))
  return articles[index]
}

export async function deleteArticle(id: number): Promise<boolean> {
  const articles = await getAllArticles()
  const filtered = articles.filter(a => a.id !== id)
  if (filtered.length === articles.length) return false
  
  await writeFile(DATA_FILE, JSON.stringify(filtered, null, 2))
  return true
}
