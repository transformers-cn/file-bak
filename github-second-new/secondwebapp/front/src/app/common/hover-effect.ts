import { Directive, HostBinding, HostListener, Input } from "@angular/core";

@Directive({
    selector: 'img[appHoverImg]',
    standalone: true
})
export class HoverEffect {

    @Input() appHoverImg!: string;
    private get originalSrc(): string {
        return this.appHoverImg;
    }

    @HostBinding('src') imgSrc!: string;

    ngOnInit(): void {
        this.imgSrc = this.originalSrc;
    }

    @HostListener('mouseover')
    onMouseOver() {
        this.imgSrc = this.originalSrc.replace('.png','_o.png');
    }

    @HostListener('mouseout')
    onMouseOut() {
        this.imgSrc = this.originalSrc.replace('_o.png','.png');
    }


}