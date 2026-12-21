// import { Component, AfterViewInit, Input, ChangeDetectorRef, inject } from '@angular/core';

// @Component({
//     selector: 'app-common-calendar',
//     template:
//     <div>
//         <label for="dateInput">select date:</label>
//         <Input type="text" id="dateInput" placeholder="pick up a date"></Input>
//         <p>select date is : {{ selectedDate }}</p>
//     </div>
// })
// export class CalendarComponent implements AfterViewInit {
//     private cdr = inject(ChangeDetectorRef);
//     ngAfterViewInit(){
//         Zapatec.calendar.setup({
//             InputField: 'dateInput',
//             ifFormat: '%Y-%m-%d',
//             showsTime: false,
//             singleClick: true,
//             weekNumbers: false
//         });
//     }
// }