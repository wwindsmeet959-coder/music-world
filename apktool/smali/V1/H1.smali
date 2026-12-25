.class public final synthetic LV1/H1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Lcom/ar/music/app/data/LyricCue;

.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:D

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Z

.field public final synthetic j:Z

.field public final synthetic k:LD2/a;

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/LyricCue;IIDLjava/lang/String;ZZLD2/a;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/H1;->d:Lcom/ar/music/app/data/LyricCue;

    iput p2, p0, LV1/H1;->e:I

    iput p3, p0, LV1/H1;->f:I

    iput-wide p4, p0, LV1/H1;->g:D

    iput-object p6, p0, LV1/H1;->h:Ljava/lang/String;

    iput-boolean p7, p0, LV1/H1;->i:Z

    iput-boolean p8, p0, LV1/H1;->j:Z

    iput-object p9, p0, LV1/H1;->k:LD2/a;

    iput p10, p0, LV1/H1;->l:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    move-object v9, p1

    check-cast v9, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p1, p0, LV1/H1;->l:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v10

    iget-object v0, p0, LV1/H1;->d:Lcom/ar/music/app/data/LyricCue;

    iget v1, p0, LV1/H1;->e:I

    iget v2, p0, LV1/H1;->f:I

    iget-wide v3, p0, LV1/H1;->g:D

    iget-object v5, p0, LV1/H1;->h:Ljava/lang/String;

    iget-boolean v6, p0, LV1/H1;->i:Z

    iget-boolean v7, p0, LV1/H1;->j:Z

    iget-object v8, p0, LV1/H1;->k:LD2/a;

    invoke-static/range {v0 .. v10}, La/a;->G(Lcom/ar/music/app/data/LyricCue;IIDLjava/lang/String;ZZLD2/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
