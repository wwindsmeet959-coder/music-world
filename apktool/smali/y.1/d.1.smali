.class public final Ly/d;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:J


# direct methods
.method public synthetic constructor <init>(JI)V
    .locals 0

    iput p3, p0, Ly/d;->e:I

    iput-wide p1, p0, Ly/d;->f:J

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, Ly/d;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LB0/i;

    sget-object v0, LC/E;->c:LB0/t;

    new-instance v7, LC/D;

    sget-object v2, Ly/O;->d:Ly/O;

    iget-wide v3, p0, Ly/d;->f:J

    const/4 v6, 0x1

    const/4 v5, 0x2

    move-object v1, v7

    invoke-direct/range {v1 .. v6}, LC/D;-><init>(Ly/O;JIZ)V

    invoke-virtual {p1, v0, v7}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, LZ/d;

    iget-object v0, p1, LZ/d;->d:LZ/b;

    invoke-interface {v0}, LZ/b;->b()J

    move-result-wide v0

    invoke-static {v0, v1}, Lb0/f;->e(J)F

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    invoke-static {p1, v0}, Lp3/d;->u(LZ/d;F)Lc0/g;

    move-result-object v1

    new-instance v2, Lc0/l;

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v4, 0x5

    const/16 v5, 0x1d

    iget-wide v6, p0, Ly/d;->f:J

    if-lt v3, v5, :cond_0

    sget-object v3, Lc0/m;->a:Lc0/m;

    invoke-virtual {v3, v6, v7, v4}, Lc0/m;->a(JI)Landroid/graphics/BlendModeColorFilter;

    move-result-object v3

    goto :goto_0

    :cond_0
    new-instance v3, Landroid/graphics/PorterDuffColorFilter;

    invoke-static {v6, v7}, Lc0/p;->F(J)I

    move-result v5

    invoke-static {v4}, Lc0/p;->I(I)Landroid/graphics/PorterDuff$Mode;

    move-result-object v8

    invoke-direct {v3, v5, v8}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    :goto_0
    invoke-direct {v2, v6, v7, v4, v3}, Lc0/l;-><init>(JILandroid/graphics/ColorFilter;)V

    new-instance v3, Lr/X0;

    const/4 v4, 0x2

    invoke-direct {v3, v0, v1, v2, v4}, Lr/X0;-><init>(FLjava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p1, v3}, LZ/d;->c(LD2/c;)LA/G;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
