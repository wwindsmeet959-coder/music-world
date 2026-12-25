.class public final LC/e0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LP0/b;

.field public final synthetic g:LJ/c0;


# direct methods
.method public synthetic constructor <init>(LP0/b;LJ/c0;I)V
    .locals 0

    iput p3, p0, LC/e0;->e:I

    iput-object p1, p0, LC/e0;->f:LP0/b;

    iput-object p2, p0, LC/e0;->g:LJ/c0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget v0, p0, LC/e0;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LD2/a;

    sget-object v0, LV/n;->a:LV/n;

    new-instance v2, LC/d0;

    const/4 v1, 0x0

    invoke-direct {v2, p1, v1}, LC/d0;-><init>(LD2/a;I)V

    new-instance v4, LC/e0;

    iget-object p1, p0, LC/e0;->f:LP0/b;

    iget-object v1, p0, LC/e0;->g:LJ/c0;

    const/4 v3, 0x0

    invoke-direct {v4, p1, v1, v3}, LC/e0;-><init>(LP0/b;LJ/c0;I)V

    invoke-static {}, Lp/i0;->a()Z

    move-result p1

    if-eqz p1, :cond_2

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-ne p1, v1, :cond_0

    sget-object p1, Lp/u0;->a:Lp/u0;

    :goto_0
    move-object v12, p1

    goto :goto_1

    :cond_0
    sget-object p1, Lp/w0;->a:Lp/w0;

    goto :goto_0

    :goto_1
    invoke-static {}, Lp/i0;->a()Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance v0, Landroidx/compose/foundation/MagnifierElement;

    const-wide v7, 0x7fc000007fc00000L    # 2.247117487993712E307

    const/high16 v9, 0x7fc00000    # Float.NaN

    const/4 v3, 0x0

    const/high16 v5, 0x7fc00000    # Float.NaN

    const/4 v6, 0x1

    const/high16 v10, 0x7fc00000    # Float.NaN

    const/4 v11, 0x1

    move-object v1, v0

    invoke-direct/range {v1 .. v12}, Landroidx/compose/foundation/MagnifierElement;-><init>(LC/d0;LD2/c;LD2/c;FZJFFZLp/s0;)V

    :cond_1
    return-object v0

    :cond_2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Magnifier is only supported on API level 28 and higher."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    check-cast p1, LP0/g;

    iget-wide v0, p1, LP0/g;->a:J

    const/16 p1, 0x20

    shr-long v2, v0, p1

    long-to-int p1, v2

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    iget-object v2, p0, LC/e0;->f:LP0/b;

    invoke-interface {v2, p1}, LP0/b;->S(F)I

    move-result p1

    const-wide v3, 0xffffffffL

    and-long/2addr v0, v3

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    invoke-interface {v2, v0}, LP0/b;->S(F)I

    move-result v0

    invoke-static {p1, v0}, Lp3/d;->f(II)J

    move-result-wide v0

    new-instance p1, LP0/j;

    invoke-direct {p1, v0, v1}, LP0/j;-><init>(J)V

    iget-object v0, p0, LC/e0;->g:LJ/c0;

    invoke-interface {v0, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
