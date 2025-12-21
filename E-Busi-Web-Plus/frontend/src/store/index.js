import { createStore } from 'vuex'

export default createStore({
  state: {
    user: {
      token: localStorage.getItem('token') || '',
      userInfo: JSON.parse(localStorage.getItem('userInfo') || 'null')
    },
    cart: {
      items: []
    }
  },
  mutations: {
    SET_TOKEN(state, token) {
      state.user.token = token
      localStorage.setItem('token', token)
    },
    SET_USER_INFO(state, userInfo) {
      state.user.userInfo = userInfo
      localStorage.setItem('userInfo', JSON.stringify(userInfo))
    },
    CLEAR_USER(state) {
      state.user.token = ''
      state.user.userInfo = null
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
    },
    SET_CART(state, items) {
      state.cart.items = items
    }
  },
  getters: {
    isAuthenticated: state => !!state.user.token,
    userRole: state => state.user.userInfo?.role || '',
    cartCount: state => state.cart.items.length
  },
  actions: {
    login({ commit }, { token, userInfo }) {
      console.log('Store login action:', { token, userInfo }) // 调试用
      if (token) {
        commit('SET_TOKEN', token)
      }
      if (userInfo) {
        commit('SET_USER_INFO', userInfo)
      }
    },
    logout({ commit }) {
      commit('CLEAR_USER')
    }
  }
})

