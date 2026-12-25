.class public final synthetic LV1/b0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LV/q;

.field public final synthetic f:Lc0/u;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LV/q;Lc0/u;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/b0;->d:Ljava/lang/String;

    iput-object p2, p0, LV1/b0;->e:LV/q;

    iput-object p3, p0, LV1/b0;->f:Lc0/u;

    iput p4, p0, LV1/b0;->g:I

    iput p5, p0, LV1/b0;->h:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    move-object v3, p1

    check-cast v3, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/b0;->g:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v4

    iget-object v2, p0, LV1/b0;->f:Lc0/u;

    iget v5, p0, LV1/b0;->h:I

    iget-object v0, p0, LV1/b0;->d:Ljava/lang/String;

    iget-object v1, p0, LV1/b0;->e:LV/q;

    invoke-static/range {v0 .. v5}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
