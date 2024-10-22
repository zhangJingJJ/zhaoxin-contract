export default (data=[])=>{
  const colorList = ['#5470c6', '#91cc75', '#fac858', '#ee6666', '#73c0de', '#3ba272', '#fc8452', '#9a60b4', '#ea7ccc'];
  return {
    grid: {
      bottom: 150,
      left: 0,
      right: '10%'
    },
    legend: {
      show:true,
      bottom: '5',
      icon: 'roundRect'
    },
    tooltip: {
        trigger: "item",
      },
    // legend: {
    //   bottom: 5,
    //   left: 'center',
    // },
    series: [
      {
        name: '合同收款额统计',
        type: 'pie',
        radius: '45%',
        y:'-23%',
        itemStyle: {
          normal: {
            color: function(params) {
              return colorList[params.dataIndex]
            }
          }
        },
        data: [
          ...data
        ],
        emphasis: {
          itemStyle: {
            shadowBlur: 10,
            shadowOffsetX: 0,
            shadowColor: 'rgba(0, 0, 0, 0.5)'
          }
        }
      }
    ]
  };
}
