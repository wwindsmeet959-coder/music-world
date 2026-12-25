.class public final synthetic LV1/S0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Lcom/ar/music/app/data/Track;

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:LV1/j4;

.field public final synthetic h:LV1/S2;

.field public final synthetic i:Z

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/Track;ZZLV1/j4;LV1/S2;ZI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/S0;->d:Lcom/ar/music/app/data/Track;

    iput-boolean p2, p0, LV1/S0;->e:Z

    iput-boolean p3, p0, LV1/S0;->f:Z

    iput-object p4, p0, LV1/S0;->g:LV1/j4;

    iput-object p5, p0, LV1/S0;->h:LV1/S2;

    iput-boolean p6, p0, LV1/S0;->i:Z

    iput p7, p0, LV1/S0;->j:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p1, p0, LV1/S0;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object v0, p0, LV1/S0;->d:Lcom/ar/music/app/data/Track;

    iget-boolean v1, p0, LV1/S0;->e:Z

    iget-boolean v2, p0, LV1/S0;->f:Z

    iget-object v3, p0, LV1/S0;->g:LV1/j4;

    iget-object v4, p0, LV1/S0;->h:LV1/S2;

    iget-boolean v5, p0, LV1/S0;->i:Z

    invoke-static/range {v0 .. v7}, LE1/b;->f(Lcom/ar/music/app/data/Track;ZZLV1/j4;LV1/S2;ZLJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
