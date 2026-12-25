.class public final synthetic LV1/p0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Lcom/ar/music/app/data/Track;

.field public final synthetic e:I

.field public final synthetic f:LV1/j4;

.field public final synthetic g:LV1/S2;

.field public final synthetic h:Ljava/util/List;

.field public final synthetic i:LV/q;

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:Ljava/lang/Integer;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:LD2/a;

.field public final synthetic o:I

.field public final synthetic p:I

.field public final synthetic q:I


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/Track;ILV1/j4;LV1/S2;Ljava/util/List;LV/q;ZZLjava/lang/Integer;Ljava/lang/String;LD2/a;III)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/p0;->d:Lcom/ar/music/app/data/Track;

    iput p2, p0, LV1/p0;->e:I

    iput-object p3, p0, LV1/p0;->f:LV1/j4;

    iput-object p4, p0, LV1/p0;->g:LV1/S2;

    iput-object p5, p0, LV1/p0;->h:Ljava/util/List;

    iput-object p6, p0, LV1/p0;->i:LV/q;

    iput-boolean p7, p0, LV1/p0;->j:Z

    iput-boolean p8, p0, LV1/p0;->k:Z

    iput-object p9, p0, LV1/p0;->l:Ljava/lang/Integer;

    iput-object p10, p0, LV1/p0;->m:Ljava/lang/String;

    iput-object p11, p0, LV1/p0;->n:LD2/a;

    iput p12, p0, LV1/p0;->o:I

    iput p13, p0, LV1/p0;->p:I

    iput p14, p0, LV1/p0;->q:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v12, p1

    check-cast v12, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v1, v0, LV1/p0;->o:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v13

    iget v1, v0, LV1/p0;->p:I

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v14

    iget-object v11, v0, LV1/p0;->n:LD2/a;

    iget v15, v0, LV1/p0;->q:I

    iget-object v1, v0, LV1/p0;->d:Lcom/ar/music/app/data/Track;

    iget v2, v0, LV1/p0;->e:I

    iget-object v3, v0, LV1/p0;->f:LV1/j4;

    iget-object v4, v0, LV1/p0;->g:LV1/S2;

    iget-object v5, v0, LV1/p0;->h:Ljava/util/List;

    iget-object v6, v0, LV1/p0;->i:LV/q;

    iget-boolean v7, v0, LV1/p0;->j:Z

    iget-boolean v8, v0, LV1/p0;->k:Z

    iget-object v9, v0, LV1/p0;->l:Ljava/lang/Integer;

    iget-object v10, v0, LV1/p0;->m:Ljava/lang/String;

    invoke-static/range {v1 .. v15}, LV1/C0;->u(Lcom/ar/music/app/data/Track;ILV1/j4;LV1/S2;Ljava/util/List;LV/q;ZZLjava/lang/Integer;Ljava/lang/String;LD2/a;LJ/p;III)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
