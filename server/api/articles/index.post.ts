import { createArticle } from '../../utils/storage'

export default defineEventHandler(async (event) => {
  const body = await readBody(event)
  
  if (!body.title?.trim()) {
    throw createError({ statusCode: 400, statusMessage: 'Title is required' })
  }
  if (!body.content?.trim()) {
    throw createError({ statusCode: 400, statusMessage: 'Content is required' })
  }
  
  const article = await createArticle(body.title.trim(), body.content.trim())
  return article
})
