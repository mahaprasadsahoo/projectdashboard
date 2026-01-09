app.controller('DashboardController', function($scope, $state, AuthService) {
  $scope.username = AuthService.getUsername();
  $scope.roles = AuthService.getRoles();
  
  $scope.logout = function() {
    AuthService.logout();
    $state.go('login');
  };
});
