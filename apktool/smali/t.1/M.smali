.class public final Lt/M;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/f;


# static fields
.field public static final f:Lt/M;

.field public static final g:Lt/M;

.field public static final h:Lt/M;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, Lt/M;

    const/4 v1, 0x3

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lt/M;-><init>(II)V

    sput-object v0, Lt/M;->f:Lt/M;

    new-instance v0, Lt/M;

    const/4 v1, 0x3

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lt/M;-><init>(II)V

    sput-object v0, Lt/M;->g:Lt/M;

    new-instance v0, Lt/M;

    const/4 v1, 0x3

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lt/M;-><init>(II)V

    sput-object v0, Lt/M;->h:Lt/M;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, Lt/M;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    const/4 v0, 0x0

    sget-object v1, LJ/l;->a:LJ/W;

    const v2, 0x15733969

    iget v3, p0, Lt/M;->e:I

    packed-switch v3, :pswitch_data_0

    check-cast p1, LV/q;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    invoke-virtual {p2, v2}, LJ/p;->V(I)V

    sget-object p1, Lt/m0;->u:Ljava/util/WeakHashMap;

    invoke-static {p2}, Lt/g0;->f(LJ/p;)Lt/m0;

    move-result-object p1

    invoke-virtual {p2, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p3

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez p3, :cond_0

    if-ne v2, v1, :cond_1

    :cond_0
    new-instance v2, Lt/T;

    iget-object p1, p1, Lt/m0;->f:Lt/a;

    invoke-direct {v2, p1}, Lt/T;-><init>(Lt/a;)V

    invoke-virtual {p2, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    check-cast v2, Lt/T;

    invoke-virtual {p2, v0}, LJ/p;->q(Z)V

    return-object v2

    :pswitch_0
    check-cast p1, LV/q;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    invoke-virtual {p2, v2}, LJ/p;->V(I)V

    sget-object p1, Lt/m0;->u:Ljava/util/WeakHashMap;

    invoke-static {p2}, Lt/g0;->f(LJ/p;)Lt/m0;

    move-result-object p1

    invoke-virtual {p2, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p3

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez p3, :cond_2

    if-ne v2, v1, :cond_3

    :cond_2
    new-instance v2, Lt/T;

    iget-object p1, p1, Lt/m0;->e:Lt/a;

    invoke-direct {v2, p1}, Lt/T;-><init>(Lt/a;)V

    invoke-virtual {p2, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3
    check-cast v2, Lt/T;

    invoke-virtual {p2, v0}, LJ/p;->q(Z)V

    return-object v2

    :pswitch_1
    check-cast p1, LV/q;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    invoke-virtual {p2, v2}, LJ/p;->V(I)V

    sget-object p1, Lt/m0;->u:Ljava/util/WeakHashMap;

    invoke-static {p2}, Lt/g0;->f(LJ/p;)Lt/m0;

    move-result-object p1

    invoke-virtual {p2, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p3

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez p3, :cond_4

    if-ne v2, v1, :cond_5

    :cond_4
    new-instance v2, Lt/T;

    iget-object p1, p1, Lt/m0;->c:Lt/a;

    invoke-direct {v2, p1}, Lt/T;-><init>(Lt/a;)V

    invoke-virtual {p2, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_5
    check-cast v2, Lt/T;

    invoke-virtual {p2, v0}, LJ/p;->q(Z)V

    return-object v2

    :pswitch_2
    check-cast p1, Ls0/G;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-interface {p1, p2}, Ls0/G;->f0(I)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_3
    check-cast p1, Ls0/G;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-interface {p1, p2}, Ls0/G;->j0(I)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_4
    check-cast p1, Ls0/G;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-interface {p1, p2}, Ls0/G;->i0(I)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
