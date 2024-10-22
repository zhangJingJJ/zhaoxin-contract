export default ({detail=[],total=0})=>{
  return  {
    legend: {
      orient: 'vertical',
      right: '10',
      top: 'center',
      icon: 'circle',
      itemWidth: 8,
      itemHeight: 8,
    },
    color: ["#1890FF", "#36CBCB", "#4ECB73", "#FBD437", "#7AC0EF", "#975FE5"],
    series: [
      {
        name: 'Access From',
        type: 'pie',
        radius: ['60%', '75%'],
        avoidLabelOverlap: false,
x:'-20%',

        label: {
          show: false,
          // position: 'center'

        },
        emphasis: {
          label: {
            show: true,
            position: 'center',
            formatter(param) {
              return param.name + ' (' + param.percent  + '%)';
            },
            color:'#282828',
            fontSize:14,
          },
          labelLine: {
            lineStyle: {
              color: '#4DA5E0',
            }
          }
        },
        data: detail
      },
      {
        name: '纠纷总数量',
        type: 'pie',
        radius: ['0%', '0%'],
        x:'-20%',
        itemStyle: {
          color: 'transparent'
        },
        label: {
          position: 'inside',
          formatter: `{data|{c}}\n{serie|{a}}`,
          rich: {
            data: {
              fontWeight: '400',
              fontSize: 24,
              color: `#504F4F`,
              lineHeight: 36,
              textBorderColor: `transparent`,
              textBorderWidth: 0
            },
            serie: {
              fontSize: 16,
              color: `#504F4F`,
              textBorderColor: `transparent`,
              textBorderWidth: 0
            }
          }
        },
        labelLine: {
          show: false
        },
        data: [total]
      }
    ]
  };

}
