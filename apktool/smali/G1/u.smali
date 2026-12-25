.class public final LG1/u;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LP1/i;

.field public final b:LG1/A;

.field public final c:LF1/l;


# direct methods
.method public constructor <init>(LP1/i;LG1/A;LF1/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG1/u;->a:LP1/i;

    iput-object p2, p0, LG1/u;->b:LG1/A;

    iput-object p3, p0, LG1/u;->c:LF1/l;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 6

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LG1/u;

    if-eqz v1, :cond_2

    check-cast p1, LG1/u;

    iget-object v1, p1, LG1/u;->a:LP1/i;

    iget-object v2, p0, LG1/u;->b:LG1/A;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, p0, LG1/u;->a:LP1/i;

    if-ne v2, v1, :cond_1

    goto/16 :goto_0

    :cond_1
    iget-object v3, v2, LP1/i;->a:Landroid/content/Context;

    iget-object v4, v1, LP1/i;->a:Landroid/content/Context;

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    iget-object v3, v2, LP1/i;->b:Ljava/lang/Object;

    iget-object v4, v1, LP1/i;->b:Ljava/lang/Object;

    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/4 v3, 0x0

    invoke-static {v3, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    iget-object v4, v2, LP1/i;->d:LN1/b;

    iget-object v5, v1, LP1/i;->d:LN1/b;

    invoke-static {v4, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    iget-object v4, v2, LP1/i;->e:Ljava/lang/String;

    iget-object v5, v1, LP1/i;->e:Ljava/lang/String;

    invoke-static {v4, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    iget-object v4, v2, LP1/i;->f:Landroid/graphics/Bitmap$Config;

    iget-object v5, v1, LP1/i;->f:Landroid/graphics/Bitmap$Config;

    if-ne v4, v5, :cond_2

    invoke-static {v3, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    iget-object v3, v2, LP1/i;->h:Lr2/t;

    iget-object v4, v1, LP1/i;->h:Lr2/t;

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    iget-object v3, v2, LP1/i;->j:Lh3/m;

    iget-object v4, v1, LP1/i;->j:Lh3/m;

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    iget-boolean v3, v2, LP1/i;->l:Z

    iget-boolean v4, v1, LP1/i;->l:Z

    if-ne v3, v4, :cond_2

    iget-boolean v3, v2, LP1/i;->m:Z

    iget-boolean v4, v1, LP1/i;->m:Z

    if-ne v3, v4, :cond_2

    iget-boolean v3, v2, LP1/i;->n:Z

    iget-boolean v4, v1, LP1/i;->n:Z

    if-ne v3, v4, :cond_2

    iget-boolean v3, v2, LP1/i;->o:Z

    iget-boolean v4, v1, LP1/i;->o:Z

    if-ne v3, v4, :cond_2

    iget-object v3, v2, LP1/i;->p:LP1/b;

    iget-object v4, v1, LP1/i;->p:LP1/b;

    if-ne v3, v4, :cond_2

    iget-object v3, v2, LP1/i;->q:LP1/b;

    iget-object v4, v1, LP1/i;->q:LP1/b;

    if-ne v3, v4, :cond_2

    iget-object v3, v2, LP1/i;->r:LP1/b;

    iget-object v4, v1, LP1/i;->r:LP1/b;

    if-ne v3, v4, :cond_2

    iget-object v3, v2, LP1/i;->x:LQ1/h;

    iget-object v4, v1, LP1/i;->x:LQ1/h;

    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    iget-object v3, v2, LP1/i;->y:LQ1/f;

    iget-object v4, v1, LP1/i;->y:LQ1/f;

    if-ne v3, v4, :cond_2

    iget-object v3, v2, LP1/i;->g:LQ1/d;

    iget-object v4, v1, LP1/i;->g:LQ1/d;

    if-ne v3, v4, :cond_2

    iget-object v2, v2, LP1/i;->z:LP1/o;

    iget-object v1, v1, LP1/i;->z:LP1/o;

    invoke-virtual {v2, v1}, LP1/o;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    :goto_0
    iget-object v1, p0, LG1/u;->c:LF1/l;

    iget-object p1, p1, LG1/u;->c:LF1/l;

    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    return v0
.end method

.method public final hashCode()I
    .locals 5

    iget-object v0, p0, LG1/u;->b:LG1/A;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LG1/u;->a:LP1/i;

    iget-object v1, v0, LP1/i;->a:Landroid/content/Context;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    const/16 v2, 0x1f

    mul-int/2addr v1, v2

    iget-object v3, v0, LP1/i;->b:Ljava/lang/Object;

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    add-int/2addr v3, v1

    mul-int/lit16 v3, v3, 0x3c1

    const/4 v1, 0x0

    iget-object v4, v0, LP1/i;->d:LN1/b;

    if-eqz v4, :cond_0

    invoke-virtual {v4}, LN1/b;->hashCode()I

    move-result v4

    goto :goto_0

    :cond_0
    move v4, v1

    :goto_0
    add-int/2addr v3, v4

    mul-int/2addr v3, v2

    iget-object v4, v0, LP1/i;->e:Ljava/lang/String;

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :cond_1
    add-int/2addr v3, v1

    mul-int/2addr v3, v2

    iget-object v1, v0, LP1/i;->f:Landroid/graphics/Bitmap$Config;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v3

    mul-int/lit16 v1, v1, 0x3c1

    iget-object v3, v0, LP1/i;->h:Lr2/t;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v3, 0x1

    add-int/2addr v3, v1

    mul-int/2addr v3, v2

    iget-object v1, v0, LP1/i;->j:Lh3/m;

    iget-object v1, v1, Lh3/m;->d:[Ljava/lang/String;

    invoke-static {v1}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result v1

    add-int/2addr v3, v1

    mul-int/2addr v3, v2

    iget-boolean v1, v0, LP1/i;->l:Z

    invoke-static {v3, v2, v1}, Lm0/a;->b(IIZ)I

    move-result v1

    iget-boolean v3, v0, LP1/i;->m:Z

    invoke-static {v1, v2, v3}, Lm0/a;->b(IIZ)I

    move-result v1

    iget-boolean v3, v0, LP1/i;->n:Z

    invoke-static {v1, v2, v3}, Lm0/a;->b(IIZ)I

    move-result v1

    iget-boolean v3, v0, LP1/i;->o:Z

    invoke-static {v1, v2, v3}, Lm0/a;->b(IIZ)I

    move-result v1

    iget-object v3, v0, LP1/i;->p:LP1/b;

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    add-int/2addr v3, v1

    mul-int/2addr v3, v2

    iget-object v1, v0, LP1/i;->q:LP1/b;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v3

    mul-int/2addr v1, v2

    iget-object v3, v0, LP1/i;->r:LP1/b;

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    add-int/2addr v3, v1

    mul-int/2addr v3, v2

    iget-object v1, v0, LP1/i;->x:LQ1/h;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v3

    mul-int/2addr v1, v2

    iget-object v3, v0, LP1/i;->y:LQ1/f;

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    add-int/2addr v3, v1

    mul-int/2addr v3, v2

    iget-object v1, v0, LP1/i;->g:LQ1/d;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v3

    mul-int/2addr v1, v2

    iget-object v0, v0, LP1/i;->z:LP1/o;

    iget-object v0, v0, LP1/o;->d:Ljava/util/Map;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    mul-int/2addr v0, v2

    iget-object v1, p0, LG1/u;->c:LF1/l;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method
