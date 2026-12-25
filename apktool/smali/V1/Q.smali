.class public final synthetic LV1/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Lcom/ar/music/app/data/Track;

.field public final synthetic e:Ljava/util/ArrayList;

.field public final synthetic f:LV1/j4;

.field public final synthetic g:LV1/S2;

.field public final synthetic h:LV/q;

.field public final synthetic i:Ljava/lang/Integer;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Z

.field public final synthetic l:F

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/Track;Ljava/util/ArrayList;LV1/j4;LV1/S2;LV/q;Ljava/lang/Integer;Ljava/lang/String;ZFI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/Q;->d:Lcom/ar/music/app/data/Track;

    iput-object p2, p0, LV1/Q;->e:Ljava/util/ArrayList;

    iput-object p3, p0, LV1/Q;->f:LV1/j4;

    iput-object p4, p0, LV1/Q;->g:LV1/S2;

    iput-object p5, p0, LV1/Q;->h:LV/q;

    iput-object p6, p0, LV1/Q;->i:Ljava/lang/Integer;

    iput-object p7, p0, LV1/Q;->j:Ljava/lang/String;

    iput-boolean p8, p0, LV1/Q;->k:Z

    iput p9, p0, LV1/Q;->l:F

    iput p10, p0, LV1/Q;->m:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    move-object v9, p1

    check-cast v9, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/Q;->m:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v10

    iget-object v1, p0, LV1/Q;->e:Ljava/util/ArrayList;

    iget-boolean v7, p0, LV1/Q;->k:Z

    iget v8, p0, LV1/Q;->l:F

    iget-object v0, p0, LV1/Q;->d:Lcom/ar/music/app/data/Track;

    iget-object v2, p0, LV1/Q;->f:LV1/j4;

    iget-object v3, p0, LV1/Q;->g:LV1/S2;

    iget-object v4, p0, LV1/Q;->h:LV/q;

    iget-object v5, p0, LV1/Q;->i:Ljava/lang/Integer;

    iget-object v6, p0, LV1/Q;->j:Ljava/lang/String;

    invoke-static/range {v0 .. v10}, Lp3/d;->o(Lcom/ar/music/app/data/Track;Ljava/util/ArrayList;LV1/j4;LV1/S2;LV/q;Ljava/lang/Integer;Ljava/lang/String;ZFLJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
