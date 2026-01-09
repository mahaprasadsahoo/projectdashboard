app.factory('AuthService', function() {
  return {
    getToken: () => localStorage.getItem('authToken'),
    isLoggedIn: () => !!localStorage.getItem('authToken'),
    logout: function() {
      localStorage.clear();
    },
    getUsername: () => localStorage.getItem('username'),
    getRoles: () => JSON.parse(localStorage.getItem('roles') || '[]')
  };
});