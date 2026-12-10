Introduction

The aim of this work is to analyse the effectiveness of Merge Sort and Quick Sort by running these algorithms on data of varying size and analysing their time taken to sort this data.

Objectives

To analyse the operation of Merge Sort and Quick Sort.
To analyse the time taken to run Merge Sort and Quick Sort on data sets of differing size.
To ensure that the same data is used for both of the sorts.
To ascertain which sort runs more quickly.

Method

Three different sized data sets are analysed in this benchmark. These are;
1,000 data points
10,000 data points
50,000 data points
Each sort works on duplicate instances of the data set created. Both sorts are ran 5 times per data set. The mean time in milliseconds is determined by utilising the System.nanoTime() function.
Copying of arrays does not contribute to the time taken to sort data.

Results

Data Set Size Merge Sort Time (ms) Quick Sort Time (ms)
1,000
10,000 
50,000 

Analysis

This analysis will highlight how the time taken for Merge Sort and Quick Sort to run varies with data set size. A comparison of the mean sort time for each data set will allow the faster sort to be established for each size.

Both Merge Sort and Quick Sort have been analysed in relation to one another. Duplicate data was utilised and data sets of 3 different sizes were analysed. This has allowed an illustration of the effectiveness of each sort for data of differing size.



Software Used

Java Programming Language
Visual Studio Code
System.nanoTime()
Java Random Class