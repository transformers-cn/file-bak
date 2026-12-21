import {patchState, signalStore, withComputed, withMethods, withState} from '@ngrx/signals'
import { LoginResponseDto, EOTGridKeiyakuListDto } from '../model';

export const GlobalStore = signalStore (
    {providedIn: 'root'},

    withState<{
        loginData : LoginResponseDto | null;
    }>({
        loginData: null,
    }),

    withMethods((store) => ({

        getRawBody() {
            return {
                loginData: store.loginData()
            };
        },

        // ログインデータを設定
        setGlobalStoreLoginData(dto: LoginResponseDto | null) {
            patchState(store, { loginData: dto });
        },

        // C002のサービス開始を押下時のストア保存
        updateC002StartService(response: LoginResponseDto){
            patchState(store, {
                loginData: {
                    ...store.loginData()!,
                    ankSplhonhancd: response.ankSplhonhancd,
                    userAnksplhonhancd: response.userAnksplhonhancd,
                    ankSplbuegycd: response.ankSplbuegycd,
                    userAnksplbuegycd: response.userAnksplbuegycd,
                    ankSplcd: response.ankSplcd,
                    userAnksplcd: response.userAnksplcd,
                    yoshikiFlg: response.yoshikiFlg,
                    digitalContractFlag: response.digitalContractFlag,
                    digitalOrderFlag: response.digitalOrderFlag,
                    constDaikinGroupcd: response.constDaikinGroupcd,
                    constDaikinFuzokuGroupcd: response.constDaikinFuzokuGroupcd,
                    ankSplgrpcd: response.ankSplgrpcd,
                    userAnksplgrpcd: response.userAnksplgrpcd,
                    ankSplgrpnm: response.ankSplgrpnm,
                    userAnksplgrpnm: response.userAnksplgrpnm,
                    knjstrnamn: response.knjstrnamn,
                    userKnjstrnamn: response.userKnjstrnamn,
                    ankMstrflg: response.ankMstrflg,
                    ankhontencd: response.ankhontencd,
                    secondrkbn: response.secondrkbn,
                    ankAcars: response.ankAcars,
                    canUseTELMousikomi: response.canUseTELMousikomi,
                    canUseMousikomi: response.canUseMousikomi,
                    dashboardOutputFlag: response.dashboardOutputFlag,
                    gupData: response.gupData,
                    gupDisplayFlg: response.gupDisplayFlg,
                    manryoLinkDisplayFlg: response.manryoLinkDisplayFlg,
                    ankOrderFlag: response.ankOrderFlag
                }
            })
        },

        // TopPage:loginFromA022をクリア
        clearLoginFromA022() {
            patchState(store, {
                loginData: {
                    ...store.loginData()!,
                    loginFromA022: ''
                }
            })
        },
     
     // ストアコード入力、SignalStore(root)をクリアする。
        clearInputStoreData() {
            patchState(store, {
               loginData: {
                    ...store.loginData()!,
                    ankSplhonhancd: null,
                    userAnksplhonhancd: null,
                    ankSplbuegycd: null,
                    userAnksplbuegycd: null,
                    ankSplcd: null,
                    userAnksplcd: null,
                    yoshikiFlg: null,
                    digitalContractFlag: null,
                    digitalOrderFlag: null,
                    constDaikinGroupcd: null,
                    constDaikinFuzokuGroupcd: null,
                    ankSplgrpcd: null,
                    userAnksplgrpcd: null,
                    ankSplgrpnm: null,
                    userAnksplgrpnm: null,
                    knjstrnamn: null,
                    userKnjstrnamn: null,
                    ankMstrflg: null,
                    ankhontencd: null,
                    secondrkbn: null,
                    ankAcars: null,
                    canUseTELMousikomi: null,
                    canUseMousikomi: null,
                    dashboardOutputFlag: null,
                    gupData: [],
                    gupDisplayFlg: null,
                    manryoLinkDisplayFlg: null,
                    ankOrderFlag: null
                }
            })
        },

        // シグナルストア(root)がクリアされる
        clearGlobalStoreData() {
           patchState(store, { loginData: null });
                
        },

        // 社外のHOMEを押下時の満了予定契約一覧を保存
        updateByHome(response: LoginResponseDto){
            patchState(store, {
                loginData: {
                    ...store.loginData()!,
                    gupData: response.gupData,
                    manryoLinkDisplayFlg: response.manryoLinkDisplayFlg,
                }
            })
        },



    }))

);