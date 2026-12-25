.class public final LC/i;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:J

.field public final synthetic f:LD2/a;

.field public final synthetic g:Z


# direct methods
.method public constructor <init>(JLD2/a;Z)V
    .locals 0

    iput-wide p1, p0, LC/i;->e:J

    iput-object p3, p0, LC/i;->f:LD2/a;

    iput-boolean p4, p0, LC/i;->g:Z

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    check-cast p1, LZ/d;

    iget-object v0, p1, LZ/d;->d:LZ/b;

    invoke-interface {v0}, LZ/b;->b()J

    move-result-wide v0

    invoke-static {v0, v1}, Lb0/f;->e(J)F

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    invoke-static {p1, v0}, Lp3/d;->u(LZ/d;F)Lc0/g;

    move-result-object v0

    new-instance v1, Lc0/l;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v3, 0x5

    const/16 v4, 0x1d

    iget-wide v5, p0, LC/i;->e:J

    if-lt v2, v4, :cond_0

    sget-object v2, Lc0/m;->a:Lc0/m;

    invoke-virtual {v2, v5, v6, v3}, Lc0/m;->a(JI)Landroid/graphics/BlendModeColorFilter;

    move-result-object v2

    goto :goto_0

    :cond_0
    new-instance v2, Landroid/graphics/PorterDuffColorFilter;

    invoke-static {v5, v6}, Lc0/p;->F(J)I

    move-result v4

    invoke-static {v3}, Lc0/p;->I(I)Landroid/graphics/PorterDuff$Mode;

    move-result-object v7

    invoke-direct {v2, v4, v7}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    :goto_0
    invoke-direct {v1, v5, v6, v3, v2}, Lc0/l;-><init>(JILandroid/graphics/ColorFilter;)V

    new-instance v2, LC/h;

    iget-object v3, p0, LC/i;->f:LD2/a;

    iget-boolean v4, p0, LC/i;->g:Z

    invoke-direct {v2, v3, v4, v0, v1}, LC/h;-><init>(LD2/a;ZLc0/g;Lc0/l;)V

    invoke-virtual {p1, v2}, LZ/d;->c(LD2/c;)LA/G;

    move-result-object p1

    return-object p1
.end method
