.class public final LA/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/g;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LA/c;->d:I

    iput-object p2, p0, LA/c;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LA/c;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    iget-object p2, p0, LA/c;->e:Ljava/lang/Object;

    check-cast p2, Lv0/t0;

    iget-object p2, p2, Lv0/t0;->d:LJ/f0;

    invoke-virtual {p2, p1}, LJ/f0;->i(F)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Lq2/y;

    iget-object p1, p0, LA/c;->e:Ljava/lang/Object;

    check-cast p1, Lh1/P;

    iget-object v0, p1, Lh1/P;->g:LG1/q;

    invoke-virtual {v0}, LG1/q;->a()Lh1/a0;

    move-result-object v0

    instance-of v0, v0, Lh1/Q;

    sget-object v1, Lq2/y;->a:Lq2/y;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    invoke-static {p1, v0, p2}, Lh1/P;->d(Lh1/P;ZLu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    move-object v1, p1

    :cond_0
    return-object v1

    :pswitch_1
    iget-object v0, p0, LA/c;->e:Ljava/lang/Object;

    check-cast v0, LS2/r;

    check-cast v0, LS2/q;

    iget-object v0, v0, LS2/q;->g:LS2/e;

    invoke-interface {v0, p1, p2}, LS2/t;->m(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_1

    goto :goto_0

    :cond_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    :goto_0
    return-object p1

    :pswitch_2
    iget-object p2, p0, LA/c;->e:Ljava/lang/Object;

    check-cast p2, LE2/w;

    iput-object p1, p2, LE2/w;->d:Ljava/lang/Object;

    new-instance p1, LU2/a;

    invoke-direct {p1, p0}, LU2/a;-><init>(LT2/g;)V

    throw p1

    :pswitch_3
    check-cast p1, Lq2/y;

    iget-object p1, p0, LA/c;->e:Ljava/lang/Object;

    check-cast p1, LA/A;

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x22

    if-lt p2, v0, :cond_2

    sget-object p2, LA/l;->a:LA/l;

    invoke-virtual {p1}, LA/A;->x()Landroid/view/inputmethod/InputMethodManager;

    move-result-object v0

    iget-object p1, p1, LA/A;->e:Ljava/lang/Object;

    check-cast p1, Landroid/view/View;

    invoke-virtual {p2, v0, p1}, LA/l;->a(Landroid/view/inputmethod/InputMethodManager;Landroid/view/View;)V

    :cond_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
