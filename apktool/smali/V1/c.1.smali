.class public final synthetic LV1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Li0/f;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Z

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Li0/f;Ljava/lang/String;Ljava/lang/String;ZII)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/c;->d:Li0/f;

    iput-object p2, p0, LV1/c;->e:Ljava/lang/String;

    iput-object p3, p0, LV1/c;->f:Ljava/lang/String;

    iput-boolean p4, p0, LV1/c;->g:Z

    iput p5, p0, LV1/c;->h:I

    iput p6, p0, LV1/c;->i:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v4, p1

    check-cast v4, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/c;->h:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v5

    iget-object v0, p0, LV1/c;->d:Li0/f;

    iget-object v1, p0, LV1/c;->e:Ljava/lang/String;

    iget-object v2, p0, LV1/c;->f:Ljava/lang/String;

    iget-boolean v3, p0, LV1/c;->g:Z

    iget v6, p0, LV1/c;->i:I

    invoke-static/range {v0 .. v6}, LV1/q;->d(Li0/f;Ljava/lang/String;Ljava/lang/String;ZLJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
