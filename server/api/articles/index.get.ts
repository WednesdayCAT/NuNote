import { getAllArticles } from '../../utils/storage'

export default defineEventHandler(async () => {
  const articles = await getAllArticles()
  return articles.sort((a, b) => new Date(b.createdAt).getTime() - new Date(a.createdAt).getTime())
})
