.class public final Ly/p;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LV/q;

.field public final synthetic f:LD0/g;

.field public final synthetic g:LD2/c;

.field public final synthetic h:Z

.field public final synthetic i:Ljava/util/Map;

.field public final synthetic j:LD0/J;

.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic m:I

.field public final synthetic n:I

.field public final synthetic o:LI0/k;

.field public final synthetic p:LA/G;

.field public final synthetic q:LD2/c;

.field public final synthetic r:I

.field public final synthetic s:I


# direct methods
.method public constructor <init>(LV/q;LD0/g;LD2/c;ZLjava/util/Map;LD0/J;IZIILI0/k;LA/G;LD2/c;II)V
    .locals 0

    iput-object p1, p0, Ly/p;->e:LV/q;

    iput-object p2, p0, Ly/p;->f:LD0/g;

    iput-object p3, p0, Ly/p;->g:LD2/c;

    iput-boolean p4, p0, Ly/p;->h:Z

    iput-object p5, p0, Ly/p;->i:Ljava/util/Map;

    iput-object p6, p0, Ly/p;->j:LD0/J;

    iput p7, p0, Ly/p;->k:I

    iput-boolean p8, p0, Ly/p;->l:Z

    iput p9, p0, Ly/p;->m:I

    iput p10, p0, Ly/p;->n:I

    iput-object p11, p0, Ly/p;->o:LI0/k;

    iput-object p12, p0, Ly/p;->p:LA/G;

    iput-object p13, p0, Ly/p;->q:LD2/c;

    iput p14, p0, Ly/p;->r:I

    iput p15, p0, Ly/p;->s:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v14, p1

    check-cast v14, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    iget v1, v0, Ly/p;->r:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v15

    iget v1, v0, Ly/p;->s:I

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v16

    iget-object v11, v0, Ly/p;->o:LI0/k;

    iget-object v12, v0, Ly/p;->p:LA/G;

    iget-object v1, v0, Ly/p;->e:LV/q;

    iget-object v2, v0, Ly/p;->f:LD0/g;

    iget-object v3, v0, Ly/p;->g:LD2/c;

    iget-boolean v4, v0, Ly/p;->h:Z

    iget-object v5, v0, Ly/p;->i:Ljava/util/Map;

    iget-object v6, v0, Ly/p;->j:LD0/J;

    iget v7, v0, Ly/p;->k:I

    iget-boolean v8, v0, Ly/p;->l:Z

    iget v9, v0, Ly/p;->m:I

    iget v10, v0, Ly/p;->n:I

    iget-object v13, v0, Ly/p;->q:LD2/c;

    invoke-static/range {v1 .. v16}, Ly/X;->f(LV/q;LD0/g;LD2/c;ZLjava/util/Map;LD0/J;IZIILI0/k;LA/G;LD2/c;LJ/p;II)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
