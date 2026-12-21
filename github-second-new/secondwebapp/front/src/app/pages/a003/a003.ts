import { Component, inject } from "@angular/core";
import { IncludeHeaderNew3 } from "../include-header-new3/include-header-new3";
import { IncludeFooterNew4 } from "../include-footer-new4/include-footer-new4";
import { A003ApiService } from "../../service/a003-api-service";
import { firstValueFrom } from "rxjs";
import { LoginResponse } from "../../model";
import { Router } from "@angular/router";

@Component({
    imports: [IncludeHeaderNew3, IncludeFooterNew4],
    selector: 'app-a003',
    templateUrl: './a003.html',
    styleUrl: './a003.scss',
})
export class A003 {

    readonly a003ApiService = inject(A003ApiService);
    private readonly router = inject(Router);

    async toNext() {
  
        let response: LoginResponse;
        try {
            response = await firstValueFrom(this.a003ApiService.toNext('INI'));
            if (response.code === 200) {
                console.log("Next Page is " + response.data.nextPage);
                await this.router.navigate([response.data.nextPage]);
            }
        } catch (error) {
            throw error;
        }
    }
}