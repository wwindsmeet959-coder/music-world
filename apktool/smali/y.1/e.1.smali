.class public final Ly/e;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/f;


# static fields
.field public static final f:Ly/e;

.field public static final g:Ly/e;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, Ly/e;

    const/4 v1, 0x3

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ly/e;-><init>(II)V

    sput-object v0, Ly/e;->f:Ly/e;

    new-instance v0, Ly/e;

    const/4 v1, 0x3

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Ly/e;-><init>(II)V

    sput-object v0, Ly/e;->g:Ly/e;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, Ly/e;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, Ly/e;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LD2/e;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p2, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr p3, v0

    :cond_1
    and-int/lit8 v0, p3, 0x13

    const/16 v1, 0x12

    if-ne v0, v1, :cond_3

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_2

    :cond_3
    :goto_1
    and-int/lit8 p3, p3, 0xe

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-interface {p1, p2, p3}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, LV/q;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    const p3, -0x7ec5e7f9

    invoke-virtual {p2, p3}, LJ/p;->V(I)V

    sget-object p3, LC/i0;->a:LJ/z;

    invoke-virtual {p2, p3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LC/h0;

    iget-wide v0, p3, LC/h0;->a:J

    sget-object p3, LV/n;->a:LV/n;

    invoke-virtual {p2, v0, v1}, LJ/p;->f(J)Z

    move-result v2

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_4

    sget-object v2, LJ/l;->a:LJ/W;

    if-ne v3, v2, :cond_5

    :cond_4
    new-instance v3, Ly/d;

    const/4 v2, 0x0

    invoke-direct {v3, v0, v1, v2}, Ly/d;-><init>(JI)V

    invoke-virtual {p2, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_5
    check-cast v3, LD2/c;

    invoke-static {p3, v3}, Landroidx/compose/ui/draw/a;->b(LV/q;LD2/c;)LV/q;

    move-result-object p3

    invoke-interface {p1, p3}, LV/q;->c(LV/q;)LV/q;

    move-result-object p1

    const/4 p3, 0x0

    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
