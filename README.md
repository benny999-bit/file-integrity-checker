# File Integrity Checker

## What is this project?

This is a file integrity database system written in Java that uses the SHA-256 hashing algorithm.

## What does it do?

This project stores a collection of files and their hash in a database system, FileRecords store data of the path and hash of a file. The system provides a user-configurable database path which they can add, remove, and check FileRecords.


## How do I run it?

The program is a console-based application with an interactive menu, the console assists you in the commands that are usable for each option.

## How does it work?

### Add File

System validates the file being added and checks if it has already been added. If both requirements are met a hash is generated using SHA-256 algorithm and the hash and file are stored in the system. The database is then updated.



### Remove File

System checks if file is being stored in the system and removes the file and its hash from the system. The database is then updated.


### Check File

The integrity check has 3 outcomes, file is not being tracked in the system, file has been modified, file has not been modified. If the file is being tracked the system generates a SHA-256 baseline hash for tracked files and we compare that hash to the hash stored in our system, if they are the same the file has not been modified if they are different the file has been modified.

## Limitations

- The database system is not protected

- HashGenerator reads all bytes of a file this can be a problem runtime wise with huge files

- Every change to the database system causes it to be rewritten entirely this can be a problem when a database contains a lot of files
