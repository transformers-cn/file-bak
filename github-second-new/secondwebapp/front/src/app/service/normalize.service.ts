import { Injectable } from "@angular/core";
import {convertToCapitalLetter, doubleByteToByte, onblurSmallKana} from "./charConversion"

@Injectable({
    providedIn: 'root'
})
export class NormalizeService {

    normalize(value: string): string {
        let result = value;

        result = convertToCapitalLetter(result);
        result = doubleByteToByte(result);
        result = onblurSmallKana(result);

        return result;
    }

}