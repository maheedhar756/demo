-- Inserting 3 Departments
INSERT INTO department (name) VALUES ('Engineering');
INSERT INTO department (name) VALUES ('Human Resources');
INSERT INTO department (name) VALUES ('Marketing');

-- Inserting 10 Employees (Mapping them to dept_id 1, 2, or 3)
INSERT INTO employee (name, role, dept_id) VALUES ('Alice Johnson', 'Lead Developer', 1);
INSERT INTO employee (name, role, dept_id) VALUES ('Bob Smith', 'Frontend Dev', 1);
INSERT INTO employee (name, role, dept_id) VALUES ('Charlie Brown', 'HR Manager', 2);
INSERT INTO employee (name, role, dept_id) VALUES ('Diana Prince', 'UI Designer', 1);
INSERT INTO employee (name, role, dept_id) VALUES ('Edward Norton', 'Recruiter', 2);
INSERT INTO employee (name, role, dept_id) VALUES ('Fiona Gallagher', 'SEO Specialist', 3);
INSERT INTO employee (name, role, dept_id) VALUES ('George Miller', 'Backend Dev', 1);
INSERT INTO employee (name, role, dept_id) VALUES ('Hannah Abbott', 'Social Media Manager', 3);
INSERT INTO employee (name, role, dept_id) VALUES ('Ian Wright', 'QA Tester', 1);
INSERT INTO employee (name, role, dept_id) VALUES ('Jenny Kim', 'Content Writer', 3);