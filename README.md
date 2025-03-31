# Cryptocurrency Trading Simulator

## Overview

### What will the application do?
The **Cryptocurrency Trading Simulator** allows users to simulate buying and selling cryptocurrencies in a dynamic market. Users can manage a virtual portfolio, analyze price trends, and make strategic trading decisions. The application will provide statistical insights, such as volatility, to help users refine their trading strategies and understand market behavior.

### Who will use it?
This application is designed for anyone interested in learning about cryptocurrency trading without financial risk.  
- **Beginners** can use it to better understand cryptocurrency dynamics.  
- **Experienced traders** can test and optimize their strategies in a simulated environment.  

### Why is this project of interest to me?
As someone interested in pursuing a career in **quantitative finance**, this project will provide valuable experience in calculating key financial metrics using **Java**.  
Additionally, since cryptocurrency is a rapidly growing asset class and an area I am less familiar with compared to traditional finance, this simulator will be an excellent tool for exploring market behavior and trading strategies. The high volatility and unpredictability of cryptocurrency markets will also make the simulation more engaging and challenging than a typical stock market.

## User Stories

- As a user, I want to buy and sell a specific amount of cryptocurrency at the current market price and add purchased cryptocurrency to my portfolio.  
- As a user, I want to deposit and withdraw money from my trading account.  
- As a user, I want to advance time in the simulation.  
- As a user, I want to view a summary of my account balance, crypto holdings, and overall performance over time.  
- As a user, I want to select a cryptocurrency and view statistics for it.  
- As a user, I want to view a list of my past transactions.  
- As a user, when I select the quit option within the simulator, I want to be asked to save the current state of all parts of the simulation to a file and have the option to do so or not.
- As a user, when I start the application, I want to be asked if I want to load the simulation from the last time it was saved and choose to either do so or start a new simulation from scratch.

## Instructions for End User

- You can generate the first required action related to the user story "adding multiple Xs to a Y" by clicking either the "Buy" or "Sell" button on any cryptocurrency panel in the main window.

- You can generate the second required action related to the user story "adding multiple Xs to a Y" by using the filter buttons in the transactions panel to filter your transaction history by specific cryptocurrencies.

- You can locate my visual component by looking at the main window of the application, which displays a grid of cryptocurrency panels, each with a graph of their recent price trends.

- You can save the state of my application by clicking the "Save" button at the bottom of the main window.

- You can reload the state of my application by clicking the "Reload" button at the bottom of the main window.

## Phase 4: Task 2

Sun Mar 30 17:48:55 PDT 2025  
Bought 2.0 DOT at $6.18  

Sun Mar 30 17:49:16 PDT 2025  
Filtered transactions to show 1 transaction for DOT  

Sun Mar 30 17:49:24 PDT 2025  
Bought 4.0 SOL at $118.89  

Sun Mar 30 17:49:29 PDT 2025  
Bought 3.0 SOL at $118.44  

Sun Mar 30 17:49:32 PDT 2025  
Filtered transactions to show 2 transactions for SOL  

Sun Mar 30 17:50:05 PDT 2025  
Filtered transactions to show 3 transactions for All Cryptocurrencies  

Sun Mar 30 17:50:14 PDT 2025  
Bought 10.0 AVAX at $29.45  

Sun Mar 30 17:50:16 PDT 2025  
Sold 4.0 AVAX at $29.45  

Sun Mar 30 17:50:19 PDT 2025  
Filtered transactions to show 2 transactions for SOL  

Sun Mar 30 17:50:25 PDT 2025  
Sold 3.0 SOL at $116.72  

Sun Mar 30 17:50:27 PDT 2025  
Filtered transactions to show 6 transactions for All Cryptocurrencies  

## Phase 4: Task 3

An area for improvement is the tools package, where several components share similar functionality. Many of our panels and buttons perform common tasks, such as updating displays and handling user input. By introducing a shared interface or abstract class for these components, we can reduce code duplication and make the codebase easier to maintain.

Additionally, the `CryptoPanel` class could benefit from better separation of concerns. Currently, it handles both the display of cryptocurrency information and the drawing of price charts. We could have created a separate `PriceChartPanel` class to handle the chart drawing functionality. This would also make it easier to modify the chart display or add different types of visualizations in the future.
