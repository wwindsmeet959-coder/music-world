.class public final synthetic LV1/b3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:LV1/j4;

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Lcom/ar/music/app/data/Palette;

.field public final synthetic g:LV/q;

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(LV1/j4;LV1/S2;Lcom/ar/music/app/data/Palette;LV/q;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/b3;->d:LV1/j4;

    iput-object p2, p0, LV1/b3;->e:LV1/S2;

    iput-object p3, p0, LV1/b3;->f:Lcom/ar/music/app/data/Palette;

    iput-object p4, p0, LV1/b3;->g:LV/q;

    iput p5, p0, LV1/b3;->h:I

    iput p6, p0, LV1/b3;->i:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/b3;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget-object v3, p0, LV1/b3;->g:LV/q;

    iget v4, p0, LV1/b3;->h:I

    iget-object v0, p0, LV1/b3;->d:LV1/j4;

    iget-object v1, p0, LV1/b3;->e:LV1/S2;

    iget-object v2, p0, LV1/b3;->f:Lcom/ar/music/app/data/Palette;

    invoke-static/range {v0 .. v6}, Lm0/d;->t(LV1/j4;LV1/S2;Lcom/ar/music/app/data/Palette;LV/q;ILJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
