INSERT INTO members (id, full_name, gender, date_of_birth, village, profession, alive_status, generation_number)
VALUES
    (1, 'Raghunath Sharma', 'MALE', '1940-01-12', 'Surajpur', 'Farmer', TRUE, 1),
    (2, 'Laxmi Sharma', 'FEMALE', '1945-08-03', 'Surajpur', 'Homemaker', TRUE, 1),
    (3, 'Mohan Sharma', 'MALE', '1970-06-21', 'Surajpur', 'Teacher', TRUE, 2),
    (4, 'Sita Sharma', 'FEMALE', '1975-03-09', 'Nandgaon', 'Nurse', TRUE, 2)
ON CONFLICT (id) DO NOTHING;

INSERT INTO marriages (id, member1_id, member2_id, marriage_date, active_status)
VALUES
    (1, 1, 2, '1962-02-18', TRUE),
    (2, 3, 4, '1997-11-23', TRUE)
ON CONFLICT (id) DO NOTHING;

INSERT INTO parent_child_relations (id, parent_id, child_id)
VALUES
    (1, 1, 3),
    (2, 2, 3)
ON CONFLICT (id) DO NOTHING;

INSERT INTO members (id, full_name, gender, date_of_birth, village, profession, alive_status, generation_number)
VALUES
    (5, 'Sunil Sharma', 'MALE', '1972-04-11', 'Surajpur', 'Trader', TRUE, 2),
    (6, 'Meera Sharma', 'FEMALE', '1974-09-19', 'Surajpur', 'Professor', TRUE, 2),
    (7, 'Anil Sharma', 'MALE', '1978-12-02', 'Surajpur', 'Bank Manager', TRUE, 2),
    (8, 'Pooja Sharma', 'FEMALE', '1976-06-15', 'Devpur', 'Homemaker', TRUE, 2),
    (9, 'Rajesh Verma', 'MALE', '1971-10-22', 'Nandgaon', 'Civil Engineer', TRUE, 2),
    (10, 'Kavita Sharma', 'FEMALE', '1980-03-30', 'Rampur', 'Designer', TRUE, 2),
    (11, 'Amit Sharma', 'MALE', '1998-02-10', 'Surajpur', 'Software Engineer', TRUE, 3),
    (12, 'Neha Sharma', 'FEMALE', '2000-08-28', 'Surajpur', 'Doctor', TRUE, 3),
    (13, 'Rohit Sharma', 'MALE', '2003-01-17', 'Surajpur', 'Analyst', TRUE, 3),
    (14, 'Priya Sharma', 'FEMALE', '2005-05-21', 'Surajpur', 'Student', TRUE, 3),
    (15, 'Vikram Sharma', 'MALE', '1999-11-14', 'Devpur', 'Architect', TRUE, 3),
    (16, 'Shreya Sharma', 'FEMALE', '2002-07-03', 'Devpur', 'Lawyer', TRUE, 3),
    (17, 'Kunal Sharma', 'MALE', '2004-09-12', 'Devpur', 'Consultant', TRUE, 3),
    (18, 'Isha Sharma', 'FEMALE', '2007-04-29', 'Devpur', 'Student', TRUE, 3),
    (19, 'Nitin Verma', 'MALE', '1997-12-18', 'Nandgaon', 'Product Manager', TRUE, 3),
    (20, 'Riya Verma', 'FEMALE', '2001-01-04', 'Nandgaon', 'Researcher', TRUE, 3),
    (21, 'Gaurav Verma', 'MALE', '2004-10-09', 'Nandgaon', 'Developer', TRUE, 3),
    (22, 'Tanya Verma', 'FEMALE', '2006-02-26', 'Nandgaon', 'Student', TRUE, 3),
    (23, 'Arjun Sharma', 'MALE', '2001-03-08', 'Rampur', 'Entrepreneur', TRUE, 3),
    (24, 'Diya Sharma', 'FEMALE', '2004-06-06', 'Rampur', 'Designer', TRUE, 3),
    (25, 'Rishi Sharma', 'MALE', '2007-09-22', 'Rampur', 'Student', TRUE, 3),
    (26, 'Mahi Sharma', 'FEMALE', '2010-12-11', 'Rampur', 'Student', TRUE, 3),
    (27, 'Ananya Sharma', 'FEMALE', '1999-07-19', 'Haripur', 'Data Scientist', TRUE, 3),
    (28, 'Siddharth Mehta', 'MALE', '1998-03-01', 'Jagatpur', 'Chartered Accountant', TRUE, 3),
    (29, 'Naina Sharma', 'FEMALE', '2004-11-03', 'Udaipur', 'Marketing Specialist', TRUE, 3),
    (30, 'Harsh Malhotra', 'MALE', '2002-05-25', 'Indrapur', 'Engineer', TRUE, 3),
    (31, 'Aarohi Sharma', 'FEMALE', '2000-09-14', 'Devpur', 'Teacher', TRUE, 3),
    (32, 'Manav Khanna', 'MALE', '1999-10-17', 'Rajpura', 'Doctor', TRUE, 3),
    (33, 'Ritika Sharma', 'FEMALE', '2005-03-27', 'Devpur', 'UX Designer', TRUE, 3),
    (34, 'Parth Arora', 'MALE', '2003-08-13', 'Sundarpur', 'Consultant', TRUE, 3),
    (35, 'Ayaan Sharma', 'MALE', '2023-02-12', 'Surajpur', 'Child', TRUE, 4),
    (36, 'Myra Sharma', 'FEMALE', '2025-01-10', 'Surajpur', 'Child', TRUE, 4),
    (37, 'Vivaan Mehta', 'MALE', '2024-04-09', 'Jagatpur', 'Child', TRUE, 4),
    (38, 'Kiara Mehta', 'FEMALE', '2026-01-03', 'Jagatpur', 'Child', TRUE, 4),
    (39, 'Advik Sharma', 'MALE', '2025-03-19', 'Surajpur', 'Child', TRUE, 4),
    (40, 'Sara Sharma', 'FEMALE', '2027-06-15', 'Surajpur', 'Child', TRUE, 4),
    (41, 'Reyansh Malhotra', 'MALE', '2024-08-28', 'Indrapur', 'Child', TRUE, 4),
    (42, 'Aanya Malhotra', 'FEMALE', '2026-11-04', 'Indrapur', 'Child', TRUE, 4),
    (43, 'Ivaan Sharma', 'MALE', '2025-09-09', 'Devpur', 'Child', TRUE, 4),
    (44, 'Anika Sharma', 'FEMALE', '2027-02-24', 'Devpur', 'Child', TRUE, 4),
    (45, 'Aria Khanna', 'FEMALE', '2024-12-19', 'Rajpura', 'Child', TRUE, 4),
    (46, 'Veer Khanna', 'MALE', '2026-10-05', 'Rajpura', 'Child', TRUE, 4),
    (47, 'Kabir Sharma', 'MALE', '2027-01-31', 'Devpur', 'Child', TRUE, 4),
    (48, 'Mira Sharma', 'FEMALE', '2028-04-14', 'Devpur', 'Child', TRUE, 4),
    (49, 'Rudra Arora', 'MALE', '2025-07-07', 'Sundarpur', 'Child', TRUE, 4),
    (50, 'Tara Arora', 'FEMALE', '2028-09-21', 'Sundarpur', 'Child', TRUE, 4),
    (51, 'Sneha Gupta', 'FEMALE', '1999-06-18', 'Nandgaon', 'Pharmacist', TRUE, 3),
    (52, 'Aman Sethi', 'MALE', '1998-11-29', 'Nandgaon', 'Engineer', TRUE, 3),
    (53, 'Pallavi Singh', 'FEMALE', '2005-02-16', 'Nandgaon', 'Designer', TRUE, 3),
    (54, 'Rohan Bansal', 'MALE', '2004-07-09', 'Nandgaon', 'Analyst', TRUE, 3)
ON CONFLICT (id) DO NOTHING;

INSERT INTO marriages (id, member1_id, member2_id, marriage_date, active_status)
VALUES
    (3, 5, 8, '1996-02-14', TRUE),
    (4, 6, 9, '1996-12-01', TRUE),
    (5, 7, 10, '2000-05-09', TRUE),
    (6, 11, 27, '2022-02-20', TRUE),
    (7, 12, 28, '2023-01-15', TRUE),
    (8, 13, 29, '2024-11-25', TRUE),
    (9, 14, 30, '2023-12-03', TRUE),
    (10, 15, 31, '2023-03-19', TRUE),
    (11, 16, 32, '2024-02-11', TRUE),
    (12, 17, 33, '2026-01-16', TRUE),
    (13, 18, 34, '2024-10-02', TRUE),
    (14, 19, 51, '2022-06-07', TRUE),
    (15, 20, 52, '2024-04-12', TRUE),
    (16, 21, 53, '2026-02-21', TRUE),
    (17, 22, 54, '2025-12-19', TRUE)
ON CONFLICT (id) DO NOTHING;

INSERT INTO parent_child_relations (id, parent_id, child_id)
VALUES
    (3, 1, 5), (4, 2, 5),
    (5, 1, 6), (6, 2, 6),
    (7, 1, 7), (8, 2, 7),

    (9, 3, 11), (10, 4, 11),
    (11, 3, 12), (12, 4, 12),
    (13, 3, 13), (14, 4, 13),
    (15, 3, 14), (16, 4, 14),

    (17, 5, 15), (18, 8, 15),
    (19, 5, 16), (20, 8, 16),
    (21, 5, 17), (22, 8, 17),
    (23, 5, 18), (24, 8, 18),

    (25, 6, 19), (26, 9, 19),
    (27, 6, 20), (28, 9, 20),
    (29, 6, 21), (30, 9, 21),
    (31, 6, 22), (32, 9, 22),

    (33, 7, 23), (34, 10, 23),
    (35, 7, 24), (36, 10, 24),
    (37, 7, 25), (38, 10, 25),
    (39, 7, 26), (40, 10, 26),

    (41, 11, 35), (42, 27, 35),
    (43, 11, 36), (44, 27, 36),
    (45, 12, 37), (46, 28, 37),
    (47, 12, 38), (48, 28, 38),
    (49, 13, 39), (50, 29, 39),
    (51, 13, 40), (52, 29, 40),
    (53, 14, 41), (54, 30, 41),
    (55, 14, 42), (56, 30, 42),
    (57, 15, 43), (58, 31, 43),
    (59, 15, 44), (60, 31, 44),
    (61, 16, 45), (62, 32, 45),
    (63, 16, 46), (64, 32, 46),
    (65, 17, 47), (66, 33, 47),
    (67, 17, 48), (68, 33, 48),
    (69, 18, 49), (70, 34, 49),
    (71, 18, 50), (72, 34, 50)
ON CONFLICT (id) DO NOTHING;

INSERT INTO news_updates (id, title, summary, content, active_status)
VALUES
    (1, 'Family archive opened', 'The Jamsi lineage archive is ready for family members to explore and improve.', 'We have started collecting names, relationships, photographs, and memories in one shared place. Family members can now search the archive, browse the tree, and contribute important material over time.', TRUE),
    (2, 'Photograph collection begins', 'Please add old and new family photographs to help preserve visual memories.', 'The picture repository is intended for wedding photos, village memories, portraits, milestone events, and rare older images. Add a clear title and a short note so future generations understand the context.', TRUE)
ON CONFLICT (id) DO NOTHING;
