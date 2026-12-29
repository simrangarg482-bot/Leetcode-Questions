/*
// Definition for Employee.
class Employee {
    public int id;
    public int importance;
    public List<Integer> subordinates;
};
*/
class Solution {
    public int bfs(int id, Map<Integer, Employee> map) {
        Queue<Integer> q = new LinkedList<>();
        int count = 0;
        q.add(id);
        while(q.size() > 0) {
            int front = q.poll();
            Employee emp = map.get(front);
            // Add current employee's importance
            count += emp.importance;
            // Add all subordinates to the queue
            for(int ele : emp.subordinates) {
                q.add(ele);
            }
        }
        return count;
    }
    public int getImportance(List<Employee> employees, int id) {
        // Store employee ID -> Employee object
        Map<Integer, Employee> map = new HashMap<>();
        for(Employee emp : employees) {
            map.put(emp.id, emp);
        }
        return bfs(id, map);
    }
}