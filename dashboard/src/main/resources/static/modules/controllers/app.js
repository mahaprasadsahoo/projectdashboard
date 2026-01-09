var app = angular.module('myApp', ['ui.router']);

// Configure ui-router
app.config(function($stateProvider, $urlRouterProvider) {
  $urlRouterProvider.otherwise('/login');

  $stateProvider

    // Login State
  .state('login', {
  url: '/login',
  template: `
    <div class="login-page d-flex align-items-center justify-content-center vh-100" ng-controller="LoginController">
      <div class="login-card shadow p-4 rounded bg-white" style="min-width: 350px;">
        <h3 class="text-center mb-4">Login</h3>

        <form ng-submit="login()">
          <div class="mb-3">
            <label class="form-label">Username</label>
            <input type="text" ng-model="username" class="form-control" required>
          </div>
          <div class="mb-3">
            <label class="form-label">Password</label>
            <input type="password" ng-model="password" class="form-control" required>
          </div>
          <button type="submit" class="btn btn-primary w-100">Login</button>
          <div class="text-danger mt-3" ng-show="error">{{ error }}</div>
        </form>
      </div>
    </div>
  `
})


   // Example ui-router states
.state('dashboard', {
  url: '/dashboard',
  templateUrl: 'dashboard.html',
  controller: 'DashboardController',
  resolve: {
    auth: function(AuthService, $state) {
      if (!AuthService.isLoggedIn()) {
        $state.go('login');
      }
    }
  }
})
.state('dashboard.dashboard', {
  url: '/dashboard',
  templateUrl: 'views/landingpage.html',
  controller: 'DashboardLandingController'
})
.state('dashboard.profile', {
  url: '/profile',
  templateUrl: 'views/profile.html',
  controller: 'ProfileController'
})
.state('dashboard.projects', {
  url: '/projects',
  templateUrl: 'views/projects.html',
  controller: 'ProjectsController'
})
.state('dashboard.dailyreport', {
      url: '/dailyreport',
      templateUrl: 'views/dailyreport.html',
      controller: 'DailyReportController'
    })
.state('dashboard.employee', {
  url: '/employee',
  templateUrl: 'views/employee.html',
  controller: 'EmployeeController'
});
});