.class public final Lv/O;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:Ll/x;

.field public final synthetic h:LC/l;


# direct methods
.method public constructor <init>(IILl/x;LC/l;)V
    .locals 0

    iput p1, p0, Lv/O;->e:I

    iput p2, p0, Lv/O;->f:I

    iput-object p3, p0, Lv/O;->g:Ll/x;

    iput-object p4, p0, Lv/O;->h:LC/l;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, Lv/h;

    iget-object v0, p1, Lv/h;->c:LI0/h;

    iget v1, p0, Lv/O;->e:I

    iget v2, p1, Lv/h;->a:I

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    iget p1, p1, Lv/h;->b:I

    add-int/2addr p1, v2

    add-int/lit8 p1, p1, -0x1

    iget v3, p0, Lv/O;->f:I

    invoke-static {v3, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    if-gt v1, p1, :cond_2

    :goto_0
    iget-object v3, v0, LI0/h;->e:Ljava/lang/Object;

    check-cast v3, LD2/c;

    if-eqz v3, :cond_0

    sub-int v4, v1, v2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v3, v4}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_1

    :cond_0
    new-instance v3, Lv/f;

    invoke-direct {v3, v1}, Lv/f;-><init>(I)V

    :cond_1
    iget-object v4, p0, Lv/O;->g:Ll/x;

    invoke-virtual {v4, v1, v3}, Ll/x;->f(ILjava/lang/Object;)V

    iget-object v4, p0, Lv/O;->h:LC/l;

    iget-object v5, v4, LC/l;->g:Ljava/lang/Object;

    check-cast v5, [Ljava/lang/Object;

    iget v4, v4, LC/l;->e:I

    sub-int v4, v1, v4

    aput-object v3, v5, v4

    if-eq v1, p1, :cond_2

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
