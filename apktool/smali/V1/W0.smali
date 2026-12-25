.class public final synthetic LV1/W0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Lcom/ar/music/app/data/Track;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Z

.field public final synthetic i:Z

.field public final synthetic j:LV1/j4;

.field public final synthetic k:LV1/S2;

.field public final synthetic l:LV/q;

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/Track;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLV1/j4;LV1/S2;LV/q;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/W0;->d:Lcom/ar/music/app/data/Track;

    iput-object p2, p0, LV1/W0;->e:Ljava/lang/String;

    iput-object p3, p0, LV1/W0;->f:Ljava/lang/String;

    iput-object p4, p0, LV1/W0;->g:Ljava/lang/String;

    iput-boolean p5, p0, LV1/W0;->h:Z

    iput-boolean p6, p0, LV1/W0;->i:Z

    iput-object p7, p0, LV1/W0;->j:LV1/j4;

    iput-object p8, p0, LV1/W0;->k:LV1/S2;

    iput-object p9, p0, LV1/W0;->l:LV/q;

    iput p10, p0, LV1/W0;->m:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    move-object v9, p1

    check-cast v9, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/W0;->m:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v10

    iget-object v0, p0, LV1/W0;->d:Lcom/ar/music/app/data/Track;

    iget-object v1, p0, LV1/W0;->e:Ljava/lang/String;

    iget-object v2, p0, LV1/W0;->f:Ljava/lang/String;

    iget-object v7, p0, LV1/W0;->k:LV1/S2;

    iget-object v8, p0, LV1/W0;->l:LV/q;

    iget-object v3, p0, LV1/W0;->g:Ljava/lang/String;

    iget-boolean v4, p0, LV1/W0;->h:Z

    iget-boolean v5, p0, LV1/W0;->i:Z

    iget-object v6, p0, LV1/W0;->j:LV1/j4;

    invoke-static/range {v0 .. v10}, LE1/b;->e(Lcom/ar/music/app/data/Track;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLV1/j4;LV1/S2;LV/q;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
