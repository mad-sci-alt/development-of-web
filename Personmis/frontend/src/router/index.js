import { createRouter, createWebHistory } from 'vue-router'
import Layout from '../components/Layout.vue'

const routes = [
  {
    path: '/',
    component: Layout,
    redirect: '/departments',
    children: [
      {
        path: 'departments',
        name: 'Departments',
        component: () => import('../views/department/DepartmentList.vue'),
        meta: { title: '部门管理' }
      },
      {
        path: 'positions',
        name: 'Positions',
        component: () => import('../views/position/PositionList.vue'),
        meta: { title: '职位管理' }
      },
      {
        path: 'employees',
        name: 'Employees',
        component: () => import('../views/employee/EmployeeList.vue'),
        meta: { title: '员工管理' }
      },
      {
        path: 'probations',
        name: 'Probations',
        component: () => import('../views/probation/ProbationList.vue'),
        meta: { title: '试用期管理' }
      },
      {
        path: 'job-transfers',
        name: 'JobTransfers',
        component: () => import('../views/job-transfer/JobTransferList.vue'),
        meta: { title: '调岗管理' }
      },
      {
        path: 'resignations',
        name: 'Resignations',
        component: () => import('../views/resignation/ResignationList.vue'),
        meta: { title: '离职管理' }
      },
      {
        path: 'reports',
        name: 'Reports',
        component: () => import('../views/report/ReportList.vue'),
        meta: { title: '报表管理' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router

