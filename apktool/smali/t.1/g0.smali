.class public final Lt/g0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt/f0;
.implements Lt/e;


# static fields
.field public static final b:Lt/g0;


# instance fields
.field public final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lt/g0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lt/g0;-><init>(I)V

    sput-object v0, Lt/g0;->b:Lt/g0;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lt/g0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final d(ILjava/lang/String;)Lt/a;
    .locals 1

    sget-object v0, Lt/m0;->u:Ljava/util/WeakHashMap;

    new-instance v0, Lt/a;

    invoke-direct {v0, p0, p1}, Lt/a;-><init>(ILjava/lang/String;)V

    return-object v0
.end method

.method public static final e(ILjava/lang/String;)Lt/k0;
    .locals 1

    sget-object p0, Lt/m0;->u:Ljava/util/WeakHashMap;

    sget-object p0, LX0/c;->e:LX0/c;

    new-instance v0, Lt/k0;

    invoke-static {p0}, Lt/b;->k(LX0/c;)Lt/U;

    move-result-object p0

    invoke-direct {v0, p0, p1}, Lt/k0;-><init>(Lt/U;Ljava/lang/String;)V

    return-object v0
.end method

.method public static f(LJ/p;)Lt/m0;
    .locals 4

    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:LJ/Y0;

    invoke-virtual {p0, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    sget-object v1, Lt/m0;->u:Ljava/util/WeakHashMap;

    monitor-enter v1

    :try_start_0
    invoke-virtual {v1, v0}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_0

    new-instance v2, Lt/m0;

    invoke-direct {v2, v0}, Lt/m0;-><init>(Landroid/view/View;)V

    invoke-virtual {v1, v0, v2}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    check-cast v2, Lt/m0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    invoke-virtual {p0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p0, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    invoke-virtual {p0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_1

    sget-object v1, LJ/l;->a:LJ/W;

    if-ne v3, v1, :cond_2

    :cond_1
    new-instance v3, LA/w;

    const/16 v1, 0x1d

    invoke-direct {v3, v2, v0, v1}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p0, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2
    check-cast v3, LD2/c;

    invoke-static {v2, v3, p0}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    return-object v2

    :goto_1
    monitor-exit v1

    throw p0
.end method


# virtual methods
.method public b(Ls0/J;I[ILP0/k;[I)V
    .locals 0

    iget p1, p0, Lt/g0;->a:I

    packed-switch p1, :pswitch_data_0

    sget-object p1, LP0/k;->d:LP0/k;

    if-ne p4, p1, :cond_0

    const/4 p1, 0x0

    invoke-static {p3, p5, p1}, Lt/i;->c([I[IZ)V

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    invoke-static {p2, p3, p5, p1}, Lt/i;->d(I[I[IZ)V

    :goto_0
    return-void

    :pswitch_0
    sget-object p1, LP0/k;->d:LP0/k;

    if-ne p4, p1, :cond_1

    const/4 p1, 0x0

    invoke-static {p2, p3, p5, p1}, Lt/i;->d(I[I[IZ)V

    goto :goto_1

    :cond_1
    const/4 p1, 0x1

    invoke-static {p3, p5, p1}, Lt/i;->c([I[IZ)V

    :goto_1
    return-void

    :pswitch_1
    const/4 p1, 0x0

    invoke-static {p2, p3, p5, p1}, Lt/i;->d(I[I[IZ)V

    return-void

    :pswitch_2
    const/4 p1, 0x0

    invoke-static {p3, p5, p1}, Lt/i;->c([I[IZ)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public g(FZ)LV/q;
    .locals 4

    float-to-double v0, p1

    const-wide/16 v2, 0x0

    cmpl-double v0, v0, v2

    if-lez v0, :cond_0

    new-instance v0, Landroidx/compose/foundation/layout/LayoutWeightElement;

    const v1, 0x7f7fffff    # Float.MAX_VALUE

    invoke-static {p1, v1}, LE1/b;->z(FF)F

    move-result p1

    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/layout/LayoutWeightElement;-><init>(FZ)V

    return-object v0

    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "invalid weight "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string p1, "; must be greater than zero"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, Lt/g0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    const-string v0, "Arrangement#Start"

    return-object v0

    :pswitch_1
    const-string v0, "Arrangement#End"

    return-object v0

    :pswitch_2
    const-string v0, "AbsoluteArrangement#Right"

    return-object v0

    :pswitch_3
    const-string v0, "AbsoluteArrangement#Left"

    return-object v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
