.class public final LP1/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final A:LP1/d;

.field public final B:LP1/c;

.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/Object;

.field public final c:LG1/n;

.field public final d:LN1/b;

.field public final e:Ljava/lang/String;

.field public final f:Landroid/graphics/Bitmap$Config;

.field public final g:LQ1/d;

.field public final h:Lr2/t;

.field public final i:LR1/b;

.field public final j:Lh3/m;

.field public final k:LP1/q;

.field public final l:Z

.field public final m:Z

.field public final n:Z

.field public final o:Z

.field public final p:LP1/b;

.field public final q:LP1/b;

.field public final r:LP1/b;

.field public final s:LQ2/s;

.field public final t:LQ2/s;

.field public final u:LQ2/s;

.field public final v:LQ2/s;

.field public final w:Landroidx/lifecycle/N;

.field public final x:LQ1/h;

.field public final y:LQ1/f;

.field public final z:LP1/o;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/Object;LG1/n;LN1/b;Ljava/lang/String;Landroid/graphics/Bitmap$Config;LQ1/d;Lr2/t;LR1/b;Lh3/m;LP1/q;ZZZZLP1/b;LP1/b;LP1/b;LQ2/s;LQ2/s;LQ2/s;LQ2/s;Landroidx/lifecycle/N;LQ1/h;LQ1/f;LP1/o;LP1/d;LP1/c;)V
    .locals 2

    move-object v0, p0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object v1, p1

    iput-object v1, v0, LP1/i;->a:Landroid/content/Context;

    move-object v1, p2

    iput-object v1, v0, LP1/i;->b:Ljava/lang/Object;

    move-object v1, p3

    iput-object v1, v0, LP1/i;->c:LG1/n;

    move-object v1, p4

    iput-object v1, v0, LP1/i;->d:LN1/b;

    move-object v1, p5

    iput-object v1, v0, LP1/i;->e:Ljava/lang/String;

    move-object v1, p6

    iput-object v1, v0, LP1/i;->f:Landroid/graphics/Bitmap$Config;

    move-object v1, p7

    iput-object v1, v0, LP1/i;->g:LQ1/d;

    move-object v1, p8

    iput-object v1, v0, LP1/i;->h:Lr2/t;

    move-object v1, p9

    iput-object v1, v0, LP1/i;->i:LR1/b;

    move-object v1, p10

    iput-object v1, v0, LP1/i;->j:Lh3/m;

    move-object v1, p11

    iput-object v1, v0, LP1/i;->k:LP1/q;

    move v1, p12

    iput-boolean v1, v0, LP1/i;->l:Z

    move v1, p13

    iput-boolean v1, v0, LP1/i;->m:Z

    move/from16 v1, p14

    iput-boolean v1, v0, LP1/i;->n:Z

    move/from16 v1, p15

    iput-boolean v1, v0, LP1/i;->o:Z

    move-object/from16 v1, p16

    iput-object v1, v0, LP1/i;->p:LP1/b;

    move-object/from16 v1, p17

    iput-object v1, v0, LP1/i;->q:LP1/b;

    move-object/from16 v1, p18

    iput-object v1, v0, LP1/i;->r:LP1/b;

    move-object/from16 v1, p19

    iput-object v1, v0, LP1/i;->s:LQ2/s;

    move-object/from16 v1, p20

    iput-object v1, v0, LP1/i;->t:LQ2/s;

    move-object/from16 v1, p21

    iput-object v1, v0, LP1/i;->u:LQ2/s;

    move-object/from16 v1, p22

    iput-object v1, v0, LP1/i;->v:LQ2/s;

    move-object/from16 v1, p23

    iput-object v1, v0, LP1/i;->w:Landroidx/lifecycle/N;

    move-object/from16 v1, p24

    iput-object v1, v0, LP1/i;->x:LQ1/h;

    move-object/from16 v1, p25

    iput-object v1, v0, LP1/i;->y:LQ1/f;

    move-object/from16 v1, p26

    iput-object v1, v0, LP1/i;->z:LP1/o;

    move-object/from16 v1, p27

    iput-object v1, v0, LP1/i;->A:LP1/d;

    move-object/from16 v1, p28

    iput-object v1, v0, LP1/i;->B:LP1/c;

    return-void
.end method

.method public static a(LP1/i;)LP1/h;
    .locals 2

    iget-object v0, p0, LP1/i;->a:Landroid/content/Context;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LP1/h;

    invoke-direct {v1, p0, v0}, LP1/h;-><init>(LP1/i;Landroid/content/Context;)V

    return-object v1
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LP1/i;

    if-eqz v1, :cond_1

    check-cast p1, LP1/i;

    iget-object v1, p1, LP1/i;->a:Landroid/content/Context;

    iget-object v2, p0, LP1/i;->a:Landroid/content/Context;

    invoke-static {v2, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LP1/i;->b:Ljava/lang/Object;

    iget-object v2, p1, LP1/i;->b:Ljava/lang/Object;

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LP1/i;->c:LG1/n;

    iget-object v2, p1, LP1/i;->c:LG1/n;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v1, 0x0

    invoke-static {v1, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, LP1/i;->d:LN1/b;

    iget-object v3, p1, LP1/i;->d:LN1/b;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, LP1/i;->e:Ljava/lang/String;

    iget-object v3, p1, LP1/i;->e:Ljava/lang/String;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, LP1/i;->f:Landroid/graphics/Bitmap$Config;

    iget-object v3, p1, LP1/i;->f:Landroid/graphics/Bitmap$Config;

    if-ne v2, v3, :cond_1

    invoke-static {v1, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, LP1/i;->g:LQ1/d;

    iget-object v3, p1, LP1/i;->g:LQ1/d;

    if-ne v2, v3, :cond_1

    invoke-static {v1, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v1, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, LP1/i;->h:Lr2/t;

    iget-object v3, p1, LP1/i;->h:Lr2/t;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, LP1/i;->i:LR1/b;

    iget-object v3, p1, LP1/i;->i:LR1/b;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, LP1/i;->j:Lh3/m;

    iget-object v3, p1, LP1/i;->j:Lh3/m;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, LP1/i;->k:LP1/q;

    iget-object v3, p1, LP1/i;->k:LP1/q;

    invoke-virtual {v2, v3}, LP1/q;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-boolean v2, p0, LP1/i;->l:Z

    iget-boolean v3, p1, LP1/i;->l:Z

    if-ne v2, v3, :cond_1

    iget-boolean v2, p0, LP1/i;->m:Z

    iget-boolean v3, p1, LP1/i;->m:Z

    if-ne v2, v3, :cond_1

    iget-boolean v2, p0, LP1/i;->n:Z

    iget-boolean v3, p1, LP1/i;->n:Z

    if-ne v2, v3, :cond_1

    iget-boolean v2, p0, LP1/i;->o:Z

    iget-boolean v3, p1, LP1/i;->o:Z

    if-ne v2, v3, :cond_1

    iget-object v2, p0, LP1/i;->p:LP1/b;

    iget-object v3, p1, LP1/i;->p:LP1/b;

    if-ne v2, v3, :cond_1

    iget-object v2, p0, LP1/i;->q:LP1/b;

    iget-object v3, p1, LP1/i;->q:LP1/b;

    if-ne v2, v3, :cond_1

    iget-object v2, p0, LP1/i;->r:LP1/b;

    iget-object v3, p1, LP1/i;->r:LP1/b;

    if-ne v2, v3, :cond_1

    iget-object v2, p0, LP1/i;->s:LQ2/s;

    iget-object v3, p1, LP1/i;->s:LQ2/s;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, LP1/i;->t:LQ2/s;

    iget-object v3, p1, LP1/i;->t:LQ2/s;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, LP1/i;->u:LQ2/s;

    iget-object v3, p1, LP1/i;->u:LQ2/s;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, LP1/i;->v:LQ2/s;

    iget-object v3, p1, LP1/i;->v:LQ2/s;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v1, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v1, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v1, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v1, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v1, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v1, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v1, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LP1/i;->w:Landroidx/lifecycle/N;

    iget-object v2, p1, LP1/i;->w:Landroidx/lifecycle/N;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LP1/i;->x:LQ1/h;

    iget-object v2, p1, LP1/i;->x:LQ1/h;

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LP1/i;->y:LQ1/f;

    iget-object v2, p1, LP1/i;->y:LQ1/f;

    if-ne v1, v2, :cond_1

    iget-object v1, p0, LP1/i;->z:LP1/o;

    iget-object v2, p1, LP1/i;->z:LP1/o;

    invoke-virtual {v1, v2}, LP1/o;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LP1/i;->A:LP1/d;

    iget-object v2, p1, LP1/i;->A:LP1/d;

    invoke-virtual {v1, v2}, LP1/d;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LP1/i;->B:LP1/c;

    iget-object p1, p1, LP1/i;->B:LP1/c;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, LP1/i;->a:Landroid/content/Context;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, LP1/i;->b:Ljava/lang/Object;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    const/4 v0, 0x0

    iget-object v3, p0, LP1/i;->c:LG1/n;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_0

    :cond_0
    move v3, v0

    :goto_0
    add-int/2addr v2, v3

    mul-int/lit16 v2, v2, 0x3c1

    iget-object v3, p0, LP1/i;->d:LN1/b;

    if-eqz v3, :cond_1

    invoke-virtual {v3}, LN1/b;->hashCode()I

    move-result v3

    goto :goto_1

    :cond_1
    move v3, v0

    :goto_1
    add-int/2addr v2, v3

    mul-int/2addr v2, v1

    iget-object v3, p0, LP1/i;->e:Ljava/lang/String;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :cond_2
    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LP1/i;->f:Landroid/graphics/Bitmap$Config;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/lit16 v0, v0, 0x3c1

    iget-object v2, p0, LP1/i;->g:LQ1/d;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/lit16 v2, v2, 0x745f

    iget-object v0, p0, LP1/i;->h:Lr2/t;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x1

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, LP1/i;->i:LR1/b;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LP1/i;->j:Lh3/m;

    iget-object v0, v0, Lh3/m;->d:[Ljava/lang/String;

    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result v0

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LP1/i;->k:LP1/q;

    iget-object v0, v0, LP1/q;->a:Ljava/util/Map;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-boolean v2, p0, LP1/i;->l:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v2, p0, LP1/i;->m:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v2, p0, LP1/i;->n:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v2, p0, LP1/i;->o:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v2, p0, LP1/i;->p:LP1/b;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LP1/i;->q:LP1/b;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, LP1/i;->r:LP1/b;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LP1/i;->s:LQ2/s;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, LP1/i;->t:LQ2/s;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LP1/i;->u:LQ2/s;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, LP1/i;->v:LQ2/s;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LP1/i;->w:Landroidx/lifecycle/N;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, LP1/i;->x:LQ1/h;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LP1/i;->y:LQ1/f;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, LP1/i;->z:LP1/o;

    iget-object v2, v2, LP1/o;->d:Ljava/util/Map;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    const v0, -0x6bbb90ff

    mul-int/2addr v2, v0

    iget-object v0, p0, LP1/i;->A:LP1/d;

    invoke-virtual {v0}, LP1/d;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v1, p0, LP1/i;->B:LP1/c;

    invoke-virtual {v1}, LP1/c;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method
