app.controller('LoginController', ['$scope', '$http', '$state', function($scope, $http, $state) {
  $scope.login = function() {
    $http.post('/api/auth/signin', {
      username: $scope.username,
      password: $scope.password
    }).then(function(response) {
      const data = response.data;
      localStorage.setItem('authToken', data.token);
      localStorage.setItem('username', data.username);
      localStorage.setItem('roles', JSON.stringify(data.roles));

      // Use $state.go for proper navigation
      $state.go('dashboard.dashboard');
    }).catch(function() {
      $scope.error = 'Invalid username or password.';
    });
  };
}]);