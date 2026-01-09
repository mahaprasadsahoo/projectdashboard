angular.module('myApp')
.controller("DailyReportController", function($scope, $http) {
      const reportApi = "http://localhost:8080/api/reports";
      const projectApi = "http://localhost:8080/api/projects";

      $scope.reports = [];
      $scope.projects = [];
      $scope.report = {};
      $scope.showReportForm = true; // default: form is visible

	     $scope.reportFilter = {
		  type: '',
		  projectId: ''
		};
		
		$scope.dateFilter = {
		  from: null,
		  to: null
		};
		
		// Custom filter function
		$scope.customReportFilter = function (report) {
		  // Type filter
		  if ($scope.reportFilter.type && report.type !== $scope.reportFilter.type) {
		    return false;
		  }
		
		  // Project filter
		  if ($scope.reportFilter.projectId && report.projectId != $scope.reportFilter.projectId) {
		    return false;
		  }
		
		  // Date range filter
		  if ($scope.dateFilter.from) {
		    const fromDate = new Date($scope.dateFilter.from);
		    const reportDate = new Date(report.timestamp);
		    if (reportDate < fromDate) return false;
		  }
		
		  if ($scope.dateFilter.to) {
		    const toDate = new Date($scope.dateFilter.to);
		    const reportDate = new Date(report.timestamp);
		    // Make sure to include reports on 'to' date
		    if (reportDate > toDate.setHours(23, 59, 59, 999)) return false;
		  }
		
		  return true; // Passed all filters
		};


      $scope.load = function() {
        $http.get(reportApi).then(res => {
          $scope.reports = res.data;
        });
      };

      $scope.loadProjects = function() {
        $http.get(projectApi).then(res => {
          $scope.projects = res.data;
        });
      };

      $scope.syncProjectFields = function() {
        const selected = $scope.projects.find(p => p.id === $scope.report.projectId);
        if (selected) {
          $scope.report.projectCode = selected.projectcode;
          $scope.report.projectName = selected.projectname;
        }
      };

      $scope.saveReport = function() {
        const payload = angular.copy($scope.report);

        if (payload.id) {
          $http.put(reportApi + '/' + payload.id, payload).then(() => {
            $scope.report = {};
            $scope.load();
          });
        } else {
          $http.post(reportApi, payload).then(() => {
            $scope.report = {};
            $scope.load();
          });
        }
      };

      $scope.edit = function(r) {
        $scope.report = angular.copy(r);
      };

      $scope.remove = function(id) {
        if (confirm("Delete this report?")) {
          $http.delete(reportApi + '/' + id).then(() => {
            $scope.load();
          });
        }
      };

      $scope.init = function() {
        $scope.load();
        $scope.loadProjects();
      };

      $scope.init();
    });