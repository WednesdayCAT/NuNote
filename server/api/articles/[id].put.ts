import { updateArticle } from '../../utils/storage'

export default defineEventHandler(async (event) => {
  const id = Number(getRouterParam(event, 'id'))
  
  if (isNaN(id)) {
    throw createError({ statusCode: 400, statusMessage: 'Invalid ID' })
  }
  
  const body = await readBody(event)
  
  if (!body.title?.trim()) {
    throw createError({ statusCode: 400, statusMessage: 'Title is required' })
  }
  if (!body.content?.trim()) {
    throw createError({ statusCode: 400, statusMessage: 'Content is required' })
  }
  
  const article = await updateArticle(id, body.title.trim(), body.content.trim())
  
  if (!article) {
    throw createError({ statusCode: 404, statusMessage: 'Article not found' })
  }
  
  return article
})
