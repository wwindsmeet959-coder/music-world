.class public final synthetic LV1/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:I

.field public final synthetic f:J

.field public final synthetic g:Z

.field public final synthetic h:LD2/a;

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;IJZLD2/a;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/t;->d:Ljava/lang/String;

    iput p2, p0, LV1/t;->e:I

    iput-wide p3, p0, LV1/t;->f:J

    iput-boolean p5, p0, LV1/t;->g:Z

    iput-object p6, p0, LV1/t;->h:LD2/a;

    iput p7, p0, LV1/t;->i:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p1, p0, LV1/t;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object v0, p0, LV1/t;->d:Ljava/lang/String;

    iget v1, p0, LV1/t;->e:I

    iget-wide v2, p0, LV1/t;->f:J

    iget-boolean v4, p0, LV1/t;->g:Z

    iget-object v5, p0, LV1/t;->h:LD2/a;

    invoke-static/range {v0 .. v7}, Landroid/support/v4/media/session/b;->o(Ljava/lang/String;IJZLD2/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
