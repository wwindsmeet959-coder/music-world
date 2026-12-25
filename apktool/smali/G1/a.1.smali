.class public final synthetic LG1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:LG1/u;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LV/q;

.field public final synthetic g:LD2/c;

.field public final synthetic h:LD2/c;

.field public final synthetic i:LV/d;

.field public final synthetic j:Ls0/j;

.field public final synthetic k:F

.field public final synthetic l:Lc0/l;

.field public final synthetic m:I

.field public final synthetic n:Z

.field public final synthetic o:I

.field public final synthetic p:I


# direct methods
.method public synthetic constructor <init>(LG1/u;Ljava/lang/String;LV/q;LD2/c;LD2/c;LV/d;Ls0/j;FLc0/l;IZII)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG1/a;->d:LG1/u;

    iput-object p2, p0, LG1/a;->e:Ljava/lang/String;

    iput-object p3, p0, LG1/a;->f:LV/q;

    iput-object p4, p0, LG1/a;->g:LD2/c;

    iput-object p5, p0, LG1/a;->h:LD2/c;

    iput-object p6, p0, LG1/a;->i:LV/d;

    iput-object p7, p0, LG1/a;->j:Ls0/j;

    iput p8, p0, LG1/a;->k:F

    iput-object p9, p0, LG1/a;->l:Lc0/l;

    iput p10, p0, LG1/a;->m:I

    iput-boolean p11, p0, LG1/a;->n:Z

    iput p12, p0, LG1/a;->o:I

    iput p13, p0, LG1/a;->p:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 15

    move-object v0, p0

    move-object/from16 v12, p1

    check-cast v12, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    iget v1, v0, LG1/a;->o:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v13

    iget v1, v0, LG1/a;->p:I

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v14

    iget-object v1, v0, LG1/a;->d:LG1/u;

    iget-object v2, v0, LG1/a;->e:Ljava/lang/String;

    iget-object v3, v0, LG1/a;->f:LV/q;

    iget-object v4, v0, LG1/a;->g:LD2/c;

    iget-object v5, v0, LG1/a;->h:LD2/c;

    iget-object v6, v0, LG1/a;->i:LV/d;

    iget-object v7, v0, LG1/a;->j:Ls0/j;

    iget v8, v0, LG1/a;->k:F

    iget-object v9, v0, LG1/a;->l:Lc0/l;

    iget v10, v0, LG1/a;->m:I

    iget-boolean v11, v0, LG1/a;->n:Z

    invoke-static/range {v1 .. v14}, LG1/t;->a(LG1/u;Ljava/lang/String;LV/q;LD2/c;LD2/c;LV/d;Ls0/j;FLc0/l;IZLJ/p;II)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
