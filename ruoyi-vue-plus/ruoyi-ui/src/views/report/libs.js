export const toEchartsDatat = (arr = [], name = '') =>{
  if (!arr) return {keys: [], values: []}
  const keys = []
  const values = {name, data: [],type: 'bar',barWidth: 20}
  arr.forEach(item => {
    keys.push(item.name)
    values.data.push({...item})
  })
  return {keys:[...new Set(keys)], values}
};
