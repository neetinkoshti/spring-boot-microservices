SELECT acct.*, cust.*
FROM ACCOUNTS acct
         join customer cust on cust.customer_id = acct.customer_id;
