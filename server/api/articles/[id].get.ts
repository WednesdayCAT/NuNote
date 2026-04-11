import { getArticleById } from '../../utils/storage'

export default defineEventHandler(async (event) => {
  const id = Number(getRouterParam(event, 'id'))
  
  if (isNaN(id)) {
    throw createError({ statusCode: 400, statusMessage: 'Invalid ID' })
  }
  
  const article = await getArticleById(id)
  
  if (!article) {
    throw createError({ statusCode: 404, statusMessage: 'Article not found' })
  }
  
  return article
})
