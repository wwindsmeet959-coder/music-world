.class public final LZ/a;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:F

.field public final synthetic f:F

.field public final synthetic g:I

.field public final synthetic h:Z


# direct methods
.method public constructor <init>(FFIZ)V
    .locals 0

    iput p1, p0, LZ/a;->e:F

    iput p2, p0, LZ/a;->f:F

    iput p3, p0, LZ/a;->g:I

    iput-boolean p4, p0, LZ/a;->h:Z

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lc0/p;->a:LI0/E;

    check-cast p1, Lc0/M;

    iget-object v1, p1, Lc0/M;->v:LP0/b;

    invoke-interface {v1}, LP0/b;->a()F

    move-result v1

    iget v2, p0, LZ/a;->e:F

    mul-float/2addr v1, v2

    iget-object v2, p1, Lc0/M;->v:LP0/b;

    invoke-interface {v2}, LP0/b;->a()F

    move-result v2

    iget v3, p0, LZ/a;->f:F

    mul-float/2addr v2, v3

    const/4 v3, 0x0

    cmpl-float v4, v1, v3

    if-lez v4, :cond_0

    cmpl-float v3, v2, v3

    if-lez v3, :cond_0

    new-instance v3, Lc0/o;

    iget v4, p0, LZ/a;->g:I

    invoke-direct {v3, v1, v2, v4}, Lc0/o;-><init>(FFI)V

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    invoke-virtual {p1, v3}, Lc0/M;->h(Lc0/K;)V

    invoke-virtual {p1, v0}, Lc0/M;->u(Lc0/P;)V

    iget-boolean v0, p0, LZ/a;->h:Z

    invoke-virtual {p1, v0}, Lc0/M;->e(Z)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
