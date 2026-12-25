.class public abstract Landroidx/room/w;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final version:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/room/w;->version:I

    return-void
.end method


# virtual methods
.method public abstract createAllTables(Ly1/a;)V
.end method

.method public abstract dropAllTables(Ly1/a;)V
.end method

.method public abstract onCreate(Ly1/a;)V
.end method

.method public abstract onOpen(Ly1/a;)V
.end method

.method public abstract onPostMigrate(Ly1/a;)V
.end method

.method public abstract onPreMigrate(Ly1/a;)V
.end method

.method public abstract onValidateSchema(Ly1/a;)Landroidx/room/x;
.end method

.method public validateMigration(Ly1/a;)V
    .locals 1
    .annotation runtime Lq2/c;
    .end annotation

    const-string v0, "db"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "validateMigration is deprecated"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
